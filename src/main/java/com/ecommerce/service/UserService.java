package com.ecommerce.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.UserRequestDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.entity.User;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.util.ResponseStructure;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	
	public UserService(
			UserRepository userRepository,
			PasswordEncoder passwordEncoder) {

		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	

	// ===================== SAVE USER =====================

	public ResponseStructure<UserResponseDTO> saveUser(
			UserRequestDTO requestDTO) {

		if (userRepository.existsByEmail(requestDTO.getEmail())) {
			throw new NoRecordsAvailableException(
					"Email already registered: "
							+ requestDTO.getEmail());
		}

		User user = mapToEntity(requestDTO);

		User savedUser = userRepository.save(user);

		UserResponseDTO responseDTO =
				mapToResponseDTO(savedUser);

		ResponseStructure<UserResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("User saved successfully");
		res.setData(responseDTO);

		return res;
	}


	// ===================== GET ALL USERS =====================

	public ResponseStructure<List<UserResponseDTO>> getAllUsers() {

		List<User> users = userRepository.findAll();

		if (users.isEmpty()) {
			throw new NoRecordsAvailableException("No users available");
		}

		List<UserResponseDTO> responseDTOs = new ArrayList<>();

		for (User user : users) {

			UserResponseDTO responseDTO = new UserResponseDTO();

			responseDTO.setId(user.getId());
			responseDTO.setFirstName(user.getFirstName());
			responseDTO.setLastName(user.getLastName());
			responseDTO.setEmail(user.getEmail());
			responseDTO.setPhone(user.getPhone());
			responseDTO.setRole(user.getRole());
			responseDTO.setCreatedAt(user.getCreatedAt());

			responseDTOs.add(responseDTO);
		}

		ResponseStructure<List<UserResponseDTO>> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Users retrieved successfully");
		res.setData(responseDTOs);

		return res;
	}

	// ===================== GET USER BY ID =====================

	public ResponseStructure<UserResponseDTO> getUserById(Integer id) {

		User user = userRepository.findById(id)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : " + id));

		UserResponseDTO responseDTO = new UserResponseDTO();

		responseDTO.setId(user.getId());
		responseDTO.setFirstName(user.getFirstName());
		responseDTO.setLastName(user.getLastName());
		responseDTO.setEmail(user.getEmail());
		responseDTO.setPhone(user.getPhone());
		responseDTO.setRole(user.getRole());
		responseDTO.setCreatedAt(user.getCreatedAt());

		ResponseStructure<UserResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("User retrieved successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== GET USER BY EMAIL =====================

	public ResponseStructure<UserResponseDTO> getUserByEmail(String email) {

		User user = userRepository.findByEmail(email)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with email : " + email));

		UserResponseDTO responseDTO = new UserResponseDTO();

		responseDTO.setId(user.getId());
		responseDTO.setFirstName(user.getFirstName());
		responseDTO.setLastName(user.getLastName());
		responseDTO.setEmail(user.getEmail());
		responseDTO.setPhone(user.getPhone());
		responseDTO.setRole(user.getRole());
		responseDTO.setCreatedAt(user.getCreatedAt());

		ResponseStructure<UserResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("User retrieved successfully");
		res.setData(responseDTO);

		return res;
	}

	// ===================== UPDATE USER =====================

	public ResponseStructure<UserResponseDTO> updateUser(UserRequestDTO requestDTO, Integer id) {

		User user = userRepository.findById(id)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : " + id));

		user.setFirstName(requestDTO.getFirstName());
		user.setLastName(requestDTO.getLastName());
		user.setEmail(requestDTO.getEmail());
		user.setPhone(requestDTO.getPhone());
		user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
		user.setRole(requestDTO.getRole());

		User updatedUser = userRepository.save(user);

		UserResponseDTO responseDTO = new UserResponseDTO();

		responseDTO.setId(updatedUser.getId());
		responseDTO.setFirstName(updatedUser.getFirstName());
		responseDTO.setLastName(updatedUser.getLastName());
		responseDTO.setEmail(updatedUser.getEmail());
		responseDTO.setPhone(updatedUser.getPhone());
		responseDTO.setRole(updatedUser.getRole());
		responseDTO.setCreatedAt(updatedUser.getCreatedAt());

		ResponseStructure<UserResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("User updated successfully");
		res.setData(responseDTO);

		return res;
	}
	
	// ===================== DELETE USER =====================

	public ResponseStructure<String> deleteUser(Integer id) {

		User user = userRepository.findById(id)
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"User not found with id : " + id));

		userRepository.delete(user);

		ResponseStructure<String> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("User deleted successfully");
		res.setData("User deleted successfully");

		return res;
	}
	
	// ===================== REQUEST DTO -> ENTITY =====================

	private User mapToEntity(UserRequestDTO dto) {

		User user = new User();

		user.setFirstName(dto.getFirstName());
		user.setLastName(dto.getLastName());
		user.setEmail(dto.getEmail());
		user.setPhone(dto.getPhone());

		user.setPassword(
				passwordEncoder.encode(dto.getPassword()));

		user.setRole(dto.getRole());
		user.setCreatedAt(LocalDateTime.now());

		return user;
	}
	
	// ===================== ENTITY -> RESPONSE DTO =====================

	private UserResponseDTO mapToResponseDTO(User user) {

		UserResponseDTO dto = new UserResponseDTO();

		dto.setId(user.getId());
		dto.setFirstName(user.getFirstName());
		dto.setLastName(user.getLastName());
		dto.setEmail(user.getEmail());
		dto.setPhone(user.getPhone());
		dto.setRole(user.getRole());
		dto.setCreatedAt(user.getCreatedAt());

		return dto;
	}
}