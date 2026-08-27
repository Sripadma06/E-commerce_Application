package com.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.dto.OrderResponseDTO;
import com.ecommerce.entity.OrderStatus;
import com.ecommerce.service.OrderService;
import com.ecommerce.util.ResponseStructure;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/order")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// ===================== PLACE ORDER =====================

	@PostMapping
	public ResponseEntity<ResponseStructure<OrderResponseDTO>> placeOrder(
			@Valid @RequestBody OrderRequestDTO requestDTO) {

		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(orderService.placeOrder(requestDTO));
	}

	// ===================== GET ORDER BY ID =====================

	@GetMapping("/{orderId}")
	public ResponseEntity<ResponseStructure<OrderResponseDTO>> getOrderById(
			@PathVariable Integer orderId) {

		return ResponseEntity.ok(
				orderService.getOrderById(orderId));
	}

	// ===================== GET USER ORDERS =====================

	@GetMapping("/user/{userId}")
	public ResponseEntity<ResponseStructure<List<OrderResponseDTO>>> getOrdersByUser(
			@PathVariable Integer userId) {

		return ResponseEntity.ok(
				orderService.getOrdersByUser(userId));
	}

	// ===================== GET ALL ORDERS =====================

	@GetMapping
	public ResponseEntity<ResponseStructure<List<OrderResponseDTO>>> getAllOrders() {

		return ResponseEntity.ok(
				orderService.getAllOrders());
	}

	// ===================== UPDATE ORDER STATUS =====================

	@PatchMapping("/{orderId}/status")
	public ResponseEntity<ResponseStructure<OrderResponseDTO>> updateOrderStatus(
			@PathVariable Integer orderId,
			@RequestParam OrderStatus status) {

		return ResponseEntity.ok(
				orderService.updateOrderStatus(
						orderId, status));
	}
}