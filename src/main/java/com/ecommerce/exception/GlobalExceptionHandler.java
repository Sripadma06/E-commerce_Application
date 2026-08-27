package com.ecommerce.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecommerce.util.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlePNFE(ProductNotFoundException exception) {

		ResponseStructure<String> res = new ResponseStructure<>();

		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage(exception.getMessage());
		res.setData("Failure");

		return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(NoProductsAvailableException.class)
	public ResponseEntity<ResponseStructure<String>> handleNPAE(NoProductsAvailableException exception) {

		ResponseStructure<String> res = new ResponseStructure<>();

		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage(exception.getMessage());
		res.setData("Failure");

		return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidProductException.class)
	public ResponseEntity<ResponseStructure<String>> handleIPE(InvalidProductException exception) {

		ResponseStructure<String> res = new ResponseStructure<>();

		res.setStatusCode(HttpStatus.BAD_REQUEST.value());
		res.setMessage(exception.getMessage());
		res.setData("Failure");

		return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(NoRecordsAvailableException.class)
	public ResponseEntity<ResponseStructure<String>> handleNoRecordsAvailableException(
			NoRecordsAvailableException exception) {

		ResponseStructure<String> res = new ResponseStructure<>();

		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage(exception.getMessage());
		res.setData("Failure");

		return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationException(
			MethodArgumentNotValidException exception) {

		Map<String, String> errors = new LinkedHashMap<>();

		exception.getBindingResult()
				.getFieldErrors()
				.forEach(error ->
						errors.put(
								error.getField(),
								error.getDefaultMessage()));

		Map<String, Object> response = new LinkedHashMap<>();

		response.put("statusCode", HttpStatus.BAD_REQUEST.value());
		response.put("message", "Validation failed");
		response.put("errors", errors);

		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(response);
	}
}