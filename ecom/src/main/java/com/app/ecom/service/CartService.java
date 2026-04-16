package com.app.ecom.service;

import java.util.List;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.entity.CartItem;

public interface CartService {

	boolean addToCart(String userId, CartItemRequest cartItemRequest);

	boolean removeFormCart(String userId, String productId);

	List<CartItem> getCartItem(String userId);

	void clearCart(String userId);
}
