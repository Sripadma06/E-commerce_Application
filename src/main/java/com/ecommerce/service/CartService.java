package com.ecommerce.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.CartResponseDTO;
import com.ecommerce.entity.Cart;
import com.ecommerce.entity.User;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.util.ResponseStructure;

@Service
public class CartService {

	private final CartRepository cartRepository;

	private final UserRepository userRepository;

	public CartService(CartRepository cartRepository,
			UserRepository userRepository) {

		this.cartRepository = cartRepository;
		this.userRepository = userRepository;
	}

	// ===================== CREATE CART =====================

	public ResponseStructure<Cart> createCart(Integer userId) {

		User user = userRepository.findById(userId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : " + userId));

		Cart existingCart = cartRepository.findByUser(user)
				.orElse(null);

		if (existingCart != null) {
			throw new NoRecordsAvailableException(
					"Cart already exists for user id : " + userId);
		}

		Cart cart = new Cart();
		cart.setUser(user);

		Cart savedCart = cartRepository.save(cart);

		ResponseStructure<Cart> res = new ResponseStructure<>();

		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Cart created successfully");
		res.setData(savedCart);

		return res;
	}

	// ===================== GET CART BY USER =====================

	public ResponseStructure<CartResponseDTO> getCartByUser(Integer userId) {

		User user = userRepository.findById(userId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : " + userId));

		Cart cart = cartRepository.findByUser(user)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart not found for user id : " + userId));

		CartResponseDTO responseDTO = new CartResponseDTO();

		responseDTO.setId(cart.getId());
		responseDTO.setUserId(cart.getUser().getId());
		responseDTO.setUserName(cart.getUser().getFirstName());

		ResponseStructure<CartResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Cart retrieved successfully");
		res.setData(responseDTO);

		return res;
	}
	// ===================== DELETE CART =====================

	public ResponseStructure<String> deleteCart(Integer userId) {

		User user = userRepository.findById(userId)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : " + userId));

		Cart cart = cartRepository.findByUser(user)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Cart not found for user id : " + userId));

		cartRepository.delete(cart);

		ResponseStructure<String> res = new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Cart deleted successfully");
		res.setData("Cart deleted successfully");

		return res;
	}
}