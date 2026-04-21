package com.notification.microservocestream.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class OrderCreatedEvent {
	private Long id;
	private String userId;
	private BigDecimal total;
	private OrderStatus orderStatus;
	private List<OrderItemDto> items;
	private LocalDateTime createdAt;
}
