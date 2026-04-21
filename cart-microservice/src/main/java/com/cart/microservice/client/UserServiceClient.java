package com.cart.microservice.client;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.cart.microservice.dto.UserResponse;

@HttpExchange
public interface UserServiceClient {
	@GetExchange("/api/users/{id}")
	UserResponse getUserById(@PathVariable String id);
}
