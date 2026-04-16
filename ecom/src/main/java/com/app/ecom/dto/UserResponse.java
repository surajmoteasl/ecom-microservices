package com.app.ecom.dto;

import com.app.ecom.entity.UserRole;

import lombok.Data;

@Data
public class UserResponse {
	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String phone;
	private UserRole role;
	private AddressResponse addressResponse;
}
