package com.cart.microservocestream.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cart.microservocestream.dto.OrderResponse;
import com.cart.microservocestream.service.OrderService;

@RestController
@RequestMapping("/stream/api/orders")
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
