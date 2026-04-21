package com.cart.microservocestream.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.cart.microservocestream.entity.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderCreatedEvent {
	private Long id;
	private String userId;
	private BigDecimal total;
	private OrderStatus orderStatus;
	private List<OrderItemDto> items;
	private LocalDateTime createdAt;
}
