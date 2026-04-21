package com.cart.microservocestream.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import com.cart.microservocestream.client.ProductServiceClient;
import com.cart.microservocestream.client.UserServiceClient;
import com.cart.microservocestream.dto.CartItemRequest;
import com.cart.microservocestream.dto.ProductResponse;
import com.cart.microservocestream.dto.UserResponse;
import com.cart.microservocestream.entity.CartItem;
import com.cart.microservocestream.repository.CartItomRepository;
import com.cart.microservocestream.service.CartService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class CartServiceImpl implements CartService {

	private final CartItomRepository cartItomRepository;
	private final ProductServiceClient productServiceClient;
	private final UserServiceClient userServiceClient;
	int attemptCount = 0;

	public CartServiceImpl(CartItomRepository cartItomRepository, ProductServiceClient productServiceClient,
			UserServiceClient userServiceClient) {
		super();
		this.cartItomRepository = cartItomRepository;
		this.productServiceClient = productServiceClient;
		this.userServiceClient = userServiceClient;
	}

	@Override
//	just uncomment and it will work we are commenting because to try retry pattern 
	@CircuitBreaker(name = "userMicroService", fallbackMethod = "addToCartFallBack")
	// @Retry(name = "userMicroServiceRetry", fallbackMethod = "addToCartFallBack")
	public boolean addToCart(String userId, CartItemRequest cartItemRequest) {

		System.out.println("Attempt Count " + ++attemptCount);

		ProductResponse productResponse = productServiceClient.getProductById(cartItemRequest.getProductId());
		System.out.println("product response " + productResponse);
		if (productResponse == null) {
			return false;
		}
		if (productResponse.getStockQantity() < cartItemRequest.getQuantity()) {
			return false;
		}
		UserResponse userResponse = null;
		try {
		    userResponse = userServiceClient.getUserById(userId);
		} catch (RestClientException e) {
		    System.out.println("User service call failed: " + e.getMessage());
		    return false;
		}
		System.out.println("user response " + userResponse);
		if (userResponse == null) {
			return false;
		}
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

	public boolean addToCartFallBack(String userId, CartItemRequest cartItemRequest, Exception exception) {
		System.out.println("Fall Back Called " + userId + " " + cartItemRequest);
		return false;
	}
}
