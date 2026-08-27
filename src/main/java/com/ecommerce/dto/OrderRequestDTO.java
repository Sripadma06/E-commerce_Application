package com.ecommerce.dto;

import jakarta.validation.constraints.NotNull;

public class OrderRequestDTO {

	@NotNull(message = "User ID is required")
	private Integer userId;

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}
}