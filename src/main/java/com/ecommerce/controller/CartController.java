package com.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.Cart;
import com.ecommerce.service.CartService;
import com.ecommerce.util.ResponseStructure;
import com.ecommerce.dto.CartResponseDTO;

@RestController
@RequestMapping("/api/cart")
public class CartController {

	private final CartService cartService;

	public CartController(CartService cartService) {
		this.cartService = cartService;
	}

	// ===================== CREATE CART =====================

	@PostMapping("/{userId}")
	public ResponseEntity<ResponseStructure<Cart>> createCart(
			@PathVariable Integer userId) {

		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(cartService.createCart(userId));
	}

	// ===================== GET CART BY USER =====================

	@GetMapping("/user/{userId}")
	public ResponseEntity<ResponseStructure<CartResponseDTO>> getCartByUser(
			@PathVariable Integer userId) {

		return ResponseEntity.ok(
				cartService.getCartByUser(userId));
	}

	// ===================== DELETE CART =====================

	@DeleteMapping("/user/{userId}")
	public ResponseEntity<ResponseStructure<String>> deleteCart(
			@PathVariable Integer userId) {

		return ResponseEntity.ok(
				cartService.deleteCart(userId));
	}
}