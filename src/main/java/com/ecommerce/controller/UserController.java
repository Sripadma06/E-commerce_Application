package com.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.UserRequestDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.service.UserService;
import com.ecommerce.util.ResponseStructure;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	// ===================== SAVE USER =====================

	@PostMapping
	public ResponseEntity<ResponseStructure<UserResponseDTO>> saveUser(
			@Valid @RequestBody UserRequestDTO requestDTO) {

		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(userService.saveUser(requestDTO));
	}

	// ===================== GET ALL USERS =====================

	@GetMapping
	public ResponseEntity<ResponseStructure<List<UserResponseDTO>>> getAllUsers() {

		return ResponseEntity.ok(
				userService.getAllUsers());
	}

	// ===================== GET USER BY ID =====================

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> getUserById(
			@PathVariable Integer id) {

		return ResponseEntity.ok(
				userService.getUserById(id));
	}

	// ===================== GET USER BY EMAIL =====================

	@GetMapping("/email/{email}")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> getUserByEmail(
			@PathVariable String email) {

		return ResponseEntity.ok(
				userService.getUserByEmail(email));
	}

	// ===================== UPDATE USER =====================

	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<UserResponseDTO>> updateUser(
			@PathVariable Integer id,
			@RequestBody UserRequestDTO requestDTO) {

		return ResponseEntity.ok(
				userService.updateUser(requestDTO, id));
	}

	// ===================== DELETE USER =====================

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteUser(
			@PathVariable Integer id) {

		return ResponseEntity.ok(
				userService.deleteUser(id));
	}
}