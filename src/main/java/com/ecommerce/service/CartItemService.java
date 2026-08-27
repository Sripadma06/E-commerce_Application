package com.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.CartItemRequestDTO;
import com.ecommerce.dto.CartItemResponseDTO;
import com.ecommerce.entity.Cart;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Product;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.util.ResponseStructure;

@Service
public class CartItemService {

	private final CartItemRepository cartItemRepository;

	private final CartRepository cartRepository;

	private final ProductRepository productRepository;

	public CartItemService(
			CartItemRepository cartItemRepository,
			CartRepository cartRepository,
			ProductRepository productRepository) {

		this.cartItemRepository = cartItemRepository;
		this.cartRepository = cartRepository;
		this.productRepository = productRepository;
	}

	// ===================== ADD PRODUCT TO CART =====================

	public ResponseStructure<CartItemResponseDTO> addToCart(
			CartItemRequestDTO requestDTO) {

		Cart cart = cartRepository.findById(requestDTO.getCartId())
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart not found with id : "
										+ requestDTO.getCartId()));

		Product product = productRepository.findById(requestDTO.getProductId())
		        .orElseThrow(() ->
		                new NoRecordsAvailableException(
		                        "Product not found with id : "
		                                + requestDTO.getProductId()));

		if (!product.getAvailability()) {
		    throw new NoRecordsAvailableException(
		            "Product is currently unavailable");
		}

		CartItem cartItem = cartItemRepository
				.findByCartAndProduct(cart, product)
				.orElse(null);

		if (cartItem != null) {

			int newQuantity =
					cartItem.getQuantity() + requestDTO.getQuantity();

			if (newQuantity > product.getQuantity()) {
				throw new NoRecordsAvailableException(
						"Insufficient stock. Available quantity: "
								+ product.getQuantity());
			}

			cartItem.setQuantity(newQuantity);
		} else {

			if (requestDTO.getQuantity() > product.getQuantity()) {
				throw new NoRecordsAvailableException(
						"Insufficient stock. Available quantity: "
								+ product.getQuantity());
			}
		}
		cartItem = new CartItem();

		cartItem.setCart(cart);
		cartItem.setProduct(product);
		cartItem.setQuantity(requestDTO.getQuantity());

		CartItem savedCartItem =
				cartItemRepository.save(cartItem);

		CartItemResponseDTO responseDTO =
				mapToResponseDTO(savedCartItem);

		ResponseStructure<CartItemResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Product added to cart successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== GET CART ITEMS =====================

	public ResponseStructure<List<CartItemResponseDTO>> getCartItems(
			Integer cartId) {

		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart not found with id : " + cartId));

		List<CartItem> cartItems =
				cartItemRepository.findByCart(cart);

		if (cartItems.isEmpty()) {
			throw new NoRecordsAvailableException(
					"No items available in cart with id : " + cartId);
		}

		List<CartItemResponseDTO> responseDTOs =
				new ArrayList<>();

		for (CartItem cartItem : cartItems) {

			responseDTOs.add(mapToResponseDTO(cartItem));
		}

		ResponseStructure<List<CartItemResponseDTO>> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Cart items retrieved successfully");
		res.setData(responseDTOs);

		return res;
	}

	// ===================== UPDATE QUANTITY =====================

	public ResponseStructure<CartItemResponseDTO> updateQuantity(
			Integer cartItemId,
			Integer quantity) {
		
		if (quantity < 1) {
		    throw new NoRecordsAvailableException(
		            "Quantity must be at least 1");
		}

		CartItem cartItem = cartItemRepository.findById(cartItemId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart item not found with id : "
										+ cartItemId));

		Product product = cartItem.getProduct();

		if (!product.getAvailability()) {
			throw new NoRecordsAvailableException(
					"Product is currently unavailable");
		}

		if (quantity > product.getQuantity()) {
			throw new NoRecordsAvailableException(
					"Insufficient stock. Available quantity: "
							+ product.getQuantity());
		}

		cartItem.setQuantity(quantity);

		CartItem updatedCartItem =
				cartItemRepository.save(cartItem);

		CartItemResponseDTO responseDTO =
				mapToResponseDTO(updatedCartItem);

		ResponseStructure<CartItemResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Cart item quantity updated successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== REMOVE CART ITEM =====================

	public ResponseStructure<String> removeCartItem(
			Integer cartItemId) {

		CartItem cartItem = cartItemRepository.findById(cartItemId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart item not found with id : "
										+ cartItemId));

		cartItemRepository.delete(cartItem);

		ResponseStructure<String> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Cart item removed successfully");
		res.setData("Cart item removed successfully");

		return res;
	}

	// ===================== ENTITY -> RESPONSE DTO =====================

	private CartItemResponseDTO mapToResponseDTO(
			CartItem cartItem) {

		CartItemResponseDTO dto =
				new CartItemResponseDTO();

		dto.setId(cartItem.getId());
		dto.setCartId(cartItem.getCart().getId());
		dto.setProductId(cartItem.getProduct().getId());
		dto.setProductName(cartItem.getProduct().getName());
		dto.setProductPrice(cartItem.getProduct().getPrice());
		dto.setQuantity(cartItem.getQuantity());

		return dto;
	}
}