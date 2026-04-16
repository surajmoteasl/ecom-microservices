package com.app.ecom.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.OrderResponse;
import com.app.ecom.entity.CartItem;
import com.app.ecom.entity.Order;
import com.app.ecom.entity.OrderItem;
import com.app.ecom.entity.OrderStatus;
import com.app.ecom.entity.User;
import com.app.ecom.repository.CartItomRepository;
import com.app.ecom.repository.OrderRepository;
import com.app.ecom.repository.UserRepository;
import com.app.ecom.service.CartService;
import com.app.ecom.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	private final OrderRepository orderRepository;
	private final CartItomRepository cartItomRepository;
	private final UserRepository userRepository;
	private final CartService cartService;

	public OrderServiceImpl(OrderRepository orderRepository, CartItomRepository cartItomRepository,
			UserRepository userRepository, CartService cartService) {
		super();
		this.orderRepository = orderRepository;
		this.cartItomRepository = cartItomRepository;
		this.userRepository = userRepository;
		this.cartService = cartService;
	}

	@Override
	public OrderResponse createOrder(String userId) {

		List<CartItem> cartItems = cartService.getCartItem(userId);
		if (cartItems.isEmpty()) {

		}

		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
		if (userOpt.isEmpty()) {

		}
		User user = userOpt.get();

		BigDecimal totalPrice = cartItems.stream().map(cartItem -> cartItem.getPrice()).reduce(BigDecimal.ZERO,
				BigDecimal::add);

		Order order = new Order();
		order.setUser(user);
		order.setOrderStatus(OrderStatus.PENDING);
		order.setTotal(totalPrice);
		List<OrderItem> items = cartItems.stream()
				.map(item -> new OrderItem(null, item.getProduct(), item.getQuantity(), item.getPrice(), order))
				.collect(Collectors.toList());
		order.setItems(items);
		Order orderSaved = orderRepository.save(order);
		cartService.clearCart(userId);
		return null;
	}

}
