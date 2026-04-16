package com.cart.microservice.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cart.microservice.dto.CartItemRequest;
import com.cart.microservice.entity.CartItem;
import com.cart.microservice.repository.CartItomRepository;
import com.cart.microservice.service.CartService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CartServiceImpl implements CartService {

	private final CartItomRepository cartItomRepository;

	public CartServiceImpl(CartItomRepository cartItomRepository) {
		super();
		this.cartItomRepository = cartItomRepository;
	}

	@Override
	public boolean addToCart(String userId, CartItemRequest cartItemRequest) {
		CartItem existingCartItem = cartItomRepository.findByUserIdAndProductId(userId,
				String.valueOf(cartItemRequest.getProductId()));
		if (existingCartItem != null) {
			existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequest.getQuantity());
			existingCartItem.setPrice(BigDecimal.valueOf(23.3));
			cartItomRepository.save(existingCartItem);
		} else {
			CartItem cartItem = new CartItem();
			cartItem.setPrice(BigDecimal.valueOf(23.3));
			cartItem.setProductId(String.valueOf(cartItemRequest.getProductId()));
			cartItem.setUserId(userId);
			cartItem.setQuantity(cartItemRequest.getQuantity());
			cartItomRepository.save(cartItem);
		}
		return true;
	}

	@Override
	public boolean removeFormCart(String userId, String productId) {

		cartItomRepository.deleteByUserIdAndProductId(userId, productId);
		return true;
	}

	@Override
	public List<CartItem> getCartItem(String userId) {
		return cartItomRepository.findByUserId(userId);
	}

	@Override
	public void clearCart(String userId) {
		// TODO Auto-generated method stub

	}
}
