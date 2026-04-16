package com.cart.microservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cart.microservice.dto.OrderResponse;
import com.cart.microservice.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		super();
		this.orderService = orderService;
	}

	@PostMapping
	public ResponseEntity<OrderResponse> createOrder(@RequestHeader("x-user-id") String userId) {

		OrderResponse orderResponse = orderService.createOrder(userId);
		return new ResponseEntity<OrderResponse>(orderResponse, HttpStatus.CREATED);
	}
}
