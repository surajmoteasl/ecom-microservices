package com.cart.microservocestream.service;

import com.cart.microservocestream.dto.OrderResponse;

public interface OrderService {

	OrderResponse createOrder(String userId);

}
