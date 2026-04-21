package com.cart.microservice.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.cart.microservice.dto.OrderCreatedEvent;
import com.cart.microservice.dto.OrderItemDto;
import com.cart.microservice.dto.OrderResponse;
import com.cart.microservice.entity.CartItem;
import com.cart.microservice.entity.Order;
import com.cart.microservice.entity.OrderItem;
import com.cart.microservice.entity.OrderStatus;
import com.cart.microservice.repository.CartItomRepository;
import com.cart.microservice.repository.OrderRepository;
import com.cart.microservice.service.CartService;
import com.cart.microservice.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	private final OrderRepository orderRepository;
	private final CartItomRepository cartItomRepository;
	private final CartService cartService;
	private final RabbitTemplate rabbitTemplate;

	@Value("${rabbitmq.queue.name}")
	private String queueName;
	@Value("${rabbitmq.exchange.name}")
	private String exchangeName;
	@Value("${rabbitmq.routing.key}")
	private String routingKey;

	public OrderServiceImpl(OrderRepository orderRepository, CartItomRepository cartItomRepository,
			CartService cartService, RabbitTemplate rabbitTemplate) {
		super();
		this.orderRepository = orderRepository;
		this.cartItomRepository = cartItomRepository;
		this.cartService = cartService;
		this.rabbitTemplate = rabbitTemplate;
	}

	@Override
	public OrderResponse createOrder(String userId) {

		List<CartItem> cartItems = cartService.getCartItem(userId);
		if (cartItems.isEmpty()) {

		}

		BigDecimal totalPrice = cartItems.stream().map(cartItem -> cartItem.getPrice()).reduce(BigDecimal.ZERO,
				BigDecimal::add);

		Order order = new Order();
		order.setUserId(userId);
		order.setOrderStatus(OrderStatus.PENDING);
		order.setTotal(totalPrice);
		List<OrderItem> items = cartItems.stream()
				.map(item -> new OrderItem(null, item.getProductId(), item.getQuantity(), item.getPrice(), order))
				.collect(Collectors.toList());
		order.setItems(items);
		Order orderSaved = orderRepository.save(order);
		cartService.clearCart(userId);
		// publish order created EVENT
		OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(orderSaved.getId(), orderSaved.getUserId(),
				orderSaved.getTotal(), orderSaved.getOrderStatus(), mapOrderItemToOrderItemDto(orderSaved.getItems()),
				orderSaved.getCreatedAt());
		rabbitTemplate.convertAndSend(exchangeName, routingKey, orderCreatedEvent);
		return mapOrderToOrderResponse(orderSaved);
	}

 public	 OrderResponse mapOrderToOrderResponse(Order order) {
		return new OrderResponse(Long.valueOf(order.getId()), order.getTotal(), order.getOrderStatus(),
				mapOrderItemToOrderItemDto(order.getItems()));
	}

	public List<OrderItemDto> mapOrderItemToOrderItemDto(List<OrderItem> orderItems) {
		return orderItems.stream().map(orderitem -> new OrderItemDto(orderitem.getId(),
				Long.valueOf(orderitem.getProductId()), orderitem.getQuantity(), orderitem.getPrice())).toList();
	}
}
