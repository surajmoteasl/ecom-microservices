package com.cart.microservice.client;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.cart.microservice.dto.ProductResponse;

@HttpExchange
public interface ProductServiceClient {

	@GetExchange("/api/products/{id}")
	ProductResponse getProductById(@PathVariable Long id);
}
