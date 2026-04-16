package com.cart.microservice.service;

import java.util.List;

import com.cart.microservice.dto.CartItemRequest;
import com.cart.microservice.entity.CartItem;

public interface CartService {

	boolean addToCart(String userId, CartItemRequest cartItemRequest);

	boolean removeFormCart(String userId, String productId);

	List<CartItem> getCartItem(String userId);

	void clearCart(String userId);
}
