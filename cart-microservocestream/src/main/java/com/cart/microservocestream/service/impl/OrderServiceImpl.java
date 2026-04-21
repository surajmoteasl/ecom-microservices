package com.cart.microservocestream.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import com.cart.microservocestream.dto.OrderCreatedEvent;
import com.cart.microservocestream.dto.OrderItemDto;
import com.cart.microservocestream.dto.OrderResponse;
import com.cart.microservocestream.entity.CartItem;
import com.cart.microservocestream.entity.Order;
import com.cart.microservocestream.entity.OrderItem;
import com.cart.microservocestream.entity.OrderStatus;
import com.cart.microservocestream.repository.CartItomRepository;
import com.cart.microservocestream.repository.OrderRepository;
import com.cart.microservocestream.service.CartService;
import com.cart.microservocestream.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	private final OrderRepository orderRepository;
	private final CartService cartService;
	private final StreamBridge streamBridge;

	public OrderServiceImpl(OrderRepository orderRepository, CartService cartService, StreamBridge streamBridge) {
		super();
		this.orderRepository = orderRepository;
		this.cartService = cartService;
		this.streamBridge = streamBridge;
	}

//	private final RabbitTemplate rabbitTemplate;

//	@Value("${rabbitmq.queue.name}")
//	private String queueName;
//	@Value("${rabbitmq.exchange.name}")
//	private String exchangeName;
//	@Value("${rabbitmq.routing.key}")
//	private String routingKey;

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
		streamBridge.send("createOrder-out-0", orderCreatedEvent);
		return mapOrderToOrderResponse(orderSaved);
	}

	public OrderResponse mapOrderToOrderResponse(Order order) {
		return new OrderResponse(Long.valueOf(order.getId()), order.getTotal(), order.getOrderStatus(),
				mapOrderItemToOrderItemDto(order.getItems()));
	}

	public List<OrderItemDto> mapOrderItemToOrderItemDto(List<OrderItem> orderItems) {
		return orderItems.stream().map(orderitem -> new OrderItemDto(orderitem.getId(),
				Long.valueOf(orderitem.getProductId()), orderitem.getQuantity(), orderitem.getPrice())).toList();
	}
}
