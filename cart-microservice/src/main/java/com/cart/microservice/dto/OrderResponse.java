package com.cart.microservice.dto;

import java.math.BigDecimal;
import java.util.List;

import com.cart.microservice.entity.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {

	private Long id;
	private BigDecimal totalAmount;
	private OrderStatus orderStatus;
	private List<OrderItemDto> items;
}
