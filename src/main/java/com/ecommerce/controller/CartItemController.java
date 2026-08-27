package com.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.CartItemRequestDTO;
import com.ecommerce.dto.CartItemResponseDTO;
import com.ecommerce.service.CartItemService;
import com.ecommerce.util.ResponseStructure;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart-item")
public class CartItemController {

	private final CartItemService cartItemService;

	public CartItemController(CartItemService cartItemService) {
		this.cartItemService = cartItemService;
	}

	// ===================== ADD PRODUCT TO CART =====================

	@PostMapping
	public ResponseEntity<ResponseStructure<CartItemResponseDTO>> addToCart(
		       @Valid @RequestBody CartItemRequestDTO requestDTO) {

		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(cartItemService.addToCart(requestDTO));
	}

	// ===================== GET CART ITEMS =====================

	@GetMapping("/cart/{cartId}")
	public ResponseEntity<ResponseStructure<List<CartItemResponseDTO>>> getCartItems(
			@PathVariable Integer cartId) {

		return ResponseEntity.ok(
				cartItemService.getCartItems(cartId));
	}

	// ===================== UPDATE QUANTITY =====================

	@PatchMapping("/{cartItemId}/{quantity}")
	public ResponseEntity<ResponseStructure<CartItemResponseDTO>> updateQuantity(
			@PathVariable Integer cartItemId,
			@PathVariable Integer quantity) {

		return ResponseEntity.ok(
				cartItemService.updateQuantity(
						cartItemId, quantity));
	}

	// ===================== REMOVE CART ITEM =====================

	@DeleteMapping("/{cartItemId}")
	public ResponseEntity<ResponseStructure<String>> removeCartItem(
			@PathVariable Integer cartItemId) {

		return ResponseEntity.ok(
				cartItemService.removeCartItem(cartItemId));
	}
}