package com.ecommerce.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dto.OrderItemResponseDTO;
import com.ecommerce.dto.OrderResponseDTO;
import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.entity.Cart;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.OrderStatus;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderItemRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.util.ResponseStructure;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

	private final OrderItemRepository orderItemRepository;

	private final UserRepository userRepository;

	private final CartRepository cartRepository;

	private final CartItemRepository cartItemRepository;

	private final ProductRepository productRepository;

	public OrderService(
			OrderRepository orderRepository,
			OrderItemRepository orderItemRepository,
			UserRepository userRepository,
			CartRepository cartRepository,
			CartItemRepository cartItemRepository,
			ProductRepository productRepository) {

		this.orderRepository = orderRepository;
		this.orderItemRepository = orderItemRepository;
		this.userRepository = userRepository;
		this.cartRepository = cartRepository;
		this.cartItemRepository = cartItemRepository;
		this.productRepository = productRepository;
	}

	// ===================== PLACE ORDER =====================

	@Transactional
	public ResponseStructure<OrderResponseDTO> placeOrder(
			OrderRequestDTO requestDTO) {

		User user = userRepository.findById(requestDTO.getUserId())
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : "
										+ requestDTO.getUserId()));

		Cart cart = cartRepository.findByUser(user)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart not found for user id : "
										+ requestDTO.getUserId()));

		List<CartItem> cartItems =
				cartItemRepository.findByCart(cart);

		if (cartItems.isEmpty()) {
			throw new NoRecordsAvailableException(
					"Cannot place order. Cart is empty");
		}

		// ===================== VALIDATE STOCK =====================

		for (CartItem cartItem : cartItems) {

			Product product = cartItem.getProduct();

			if (!product.getAvailability()) {
				throw new NoRecordsAvailableException(
						"Product is unavailable: "
								+ product.getName());
			}

			if (cartItem.getQuantity() > product.getQuantity()) {
				throw new NoRecordsAvailableException(
						"Insufficient stock for product: "
								+ product.getName()
								+ ". Available quantity: "
								+ product.getQuantity());
			}
		}

		// ===================== CREATE ORDER =====================

		Order order = new Order();

		order.setUser(user);
		order.setOrderDate(LocalDateTime.now());
		order.setStatus(OrderStatus.PLACED);
		order.setTotalAmount(0.0);

		Order savedOrder = orderRepository.save(order);

		double totalAmount = 0.0;

		// ===================== CREATE ORDER ITEMS =====================

		for (CartItem cartItem : cartItems) {

			Product product = cartItem.getProduct();

			OrderItem orderItem = new OrderItem();

			orderItem.setOrder(savedOrder);
			orderItem.setProduct(product);
			orderItem.setQuantity(cartItem.getQuantity());

			// Snapshot current product price
			orderItem.setPrice(product.getPrice());

			OrderItem savedOrderItem =
					orderItemRepository.save(orderItem);

			savedOrder.getOrderItems().add(savedOrderItem);

			double subtotal =
					product.getPrice() * cartItem.getQuantity();

			totalAmount += subtotal;

			// ===================== REDUCE STOCK =====================

			product.setQuantity(
					product.getQuantity()
							- cartItem.getQuantity());

			if (product.getQuantity() == 0) {
				product.setAvailability(false);
			}

			productRepository.save(product);
		}

		// ===================== UPDATE ORDER TOTAL =====================

		savedOrder.setTotalAmount(totalAmount);

		Order finalOrder =
				orderRepository.save(savedOrder);

		// ===================== CLEAR CART =====================

		cartItemRepository.deleteAll(cartItems);

		OrderResponseDTO responseDTO =
				mapToResponseDTO(finalOrder);

		ResponseStructure<OrderResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Order placed successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== GET ORDER BY ID =====================

	public ResponseStructure<OrderResponseDTO> getOrderById(
			Integer orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Order not found with id : "
										+ orderId));

		OrderResponseDTO responseDTO =
				mapToResponseDTO(order);

		ResponseStructure<OrderResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Order retrieved successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== GET USER ORDERS =====================

	public ResponseStructure<List<OrderResponseDTO>> getOrdersByUser(
			Integer userId) {

		User user = userRepository.findById(userId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : "
										+ userId));

		List<Order> orders =
				orderRepository.findByUser(user);

		if (orders.isEmpty()) {
			throw new NoRecordsAvailableException(
					"No orders found for user id : " + userId);
		}

		List<OrderResponseDTO> responseDTOs =
				new ArrayList<>();

		for (Order order : orders) {

			responseDTOs.add(
					mapToResponseDTO(order));
		}

		ResponseStructure<List<OrderResponseDTO>> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("User orders retrieved successfully");
		res.setData(responseDTOs);

		return res;
	}

	// ===================== GET ALL ORDERS =====================

	public ResponseStructure<List<OrderResponseDTO>> getAllOrders() {

		List<Order> orders = orderRepository.findAll();

		if (orders.isEmpty()) {
			throw new NoRecordsAvailableException(
					"No orders available");
		}

		List<OrderResponseDTO> responseDTOs =
				new ArrayList<>();

		for (Order order : orders) {

			responseDTOs.add(
					mapToResponseDTO(order));
		}

		ResponseStructure<List<OrderResponseDTO>> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Orders retrieved successfully");
		res.setData(responseDTOs);

		return res;
	}

	// ===================== UPDATE ORDER STATUS =====================

	public ResponseStructure<OrderResponseDTO> updateOrderStatus(
			Integer orderId,
			OrderStatus status) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Order not found with id : "
										+ orderId));

		order.setStatus(status);

		Order updatedOrder =
				orderRepository.save(order);

		OrderResponseDTO responseDTO =
				mapToResponseDTO(updatedOrder);

		ResponseStructure<OrderResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Order status updated successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== MAPPING =====================

	private OrderResponseDTO mapToResponseDTO(
			Order order) {

		OrderResponseDTO dto =
				new OrderResponseDTO();

		dto.setId(order.getId());
		dto.setUserId(order.getUser().getId());
		dto.setTotalAmount(order.getTotalAmount());
		dto.setOrderDate(order.getOrderDate());
		dto.setStatus(order.getStatus());

		List<OrderItemResponseDTO> itemDTOs =
				new ArrayList<>();

		List<OrderItem> orderItems =
				orderItemRepository.findByOrder(order);

		for (OrderItem item : orderItems) {

			OrderItemResponseDTO itemDTO =
					new OrderItemResponseDTO();

			itemDTO.setId(item.getId());
			itemDTO.setProductId(
					item.getProduct().getId());
			itemDTO.setProductName(
					item.getProduct().getName());
			itemDTO.setQuantity(
					item.getQuantity());
			itemDTO.setPrice(
					item.getPrice());

			itemDTO.setSubtotal(
					item.getPrice()
							* item.getQuantity());

			itemDTOs.add(itemDTO);
		}

		dto.setOrderItems(itemDTOs);

		return dto;
	}
}