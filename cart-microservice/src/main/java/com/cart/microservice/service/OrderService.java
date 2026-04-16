package com.cart.microservice.service;

import com.cart.microservice.dto.OrderResponse;

public interface OrderService {

	OrderResponse createOrder(String userId);

}
