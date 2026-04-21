package com.cart.microservocestream.dto;

import java.math.BigDecimal;
import java.util.List;

import com.cart.microservocestream.entity.OrderStatus;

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
