package com.cart.microservocestream.service;

import java.util.List;

import com.cart.microservocestream.dto.CartItemRequest;
import com.cart.microservocestream.entity.CartItem;

public interface CartService {

	boolean addToCart(String userId, CartItemRequest cartItemRequest);

	boolean removeFormCart(String userId, String productId);

	List<CartItem> getCartItem(String userId);

	void clearCart(String userId);
}
