package com.user.microservice.dto;

import lombok.Data;

@Data
public class AddressResponse {
	private Long id;
	private String street;
	private String city;
	private String state;
	private String country;
	private String zipcode;
}
