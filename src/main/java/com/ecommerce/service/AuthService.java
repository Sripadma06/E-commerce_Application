package com.ecommerce.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.LoginRequestDTO;
import com.ecommerce.dto.LoginResponseDTO;
import com.ecommerce.entity.User;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.security.JwtService;
import com.ecommerce.util.ResponseStructure;

@Service
public class AuthService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final JwtService jwtService;

	public AuthService(
			UserRepository userRepository,
			PasswordEncoder passwordEncoder,
			JwtService jwtService) {

		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public ResponseStructure<LoginResponseDTO> login(
			LoginRequestDTO requestDTO) {

		User user = userRepository
				.findByEmail(requestDTO.getEmail())
				.orElseThrow(() ->
						new NoRecordsAvailableException(
								"Invalid email or password"));

		if (!passwordEncoder.matches(
				requestDTO.getPassword(),
				user.getPassword())) {

			throw new NoRecordsAvailableException(
					"Invalid email or password");
		}

		String token =
				jwtService.generateToken(user);

		LoginResponseDTO responseDTO =
				new LoginResponseDTO();

		responseDTO.setToken(token);
		responseDTO.setUserId(user.getId());
		responseDTO.setEmail(user.getEmail());
		responseDTO.setRole(user.getRole());

		ResponseStructure<LoginResponseDTO> res =
				new ResponseStructure<>();

		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Login successful");
		res.setData(responseDTO);

		return res;
	}
}