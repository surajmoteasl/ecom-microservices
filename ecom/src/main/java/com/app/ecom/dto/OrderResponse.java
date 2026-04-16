package com.app.ecom.dto;

import java.math.BigDecimal;
import java.util.List;

import com.app.ecom.entity.OrderStatus;

import lombok.Data;

@Data
public class OrderResponse {

	private Long id;
	private BigDecimal totalAmount;
	private OrderStatus orderStatus;
	private List<OrderItemDto> items;
}
