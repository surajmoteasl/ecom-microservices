package com.app.ecom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.entity.CartItem;
import com.app.ecom.entity.Product;
import com.app.ecom.entity.User;
import com.app.ecom.repository.CartItomRepository;
import com.app.ecom.repository.ProductRepository;
import com.app.ecom.repository.UserRepository;
import com.app.ecom.service.CartService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CartServiceImpl implements CartService {

	private final CartItomRepository cartItomRepository;
	private final ProductRepository productRepository;
	private final UserRepository userRepository;

	public CartServiceImpl(CartItomRepository cartItomRepository, ProductRepository productRepository,
			UserRepository userRepository) {
		super();
		this.cartItomRepository = cartItomRepository;
		this.productRepository = productRepository;
		this.userRepository = userRepository;
	}

	@Override
	public boolean addToCart(String userId, CartItemRequest cartItemRequest) {
		Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProductId());
		if (productOpt.isEmpty())
			return false;
		Product product = productOpt.get();
		if (product.getStockQantity() < cartItemRequest.getQuantity())
			return false;
		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
		if (userOpt.isEmpty())
			return false;
		User user = userOpt.get();

		CartItem existingCartItem = cartItomRepository.findByUserAndProduct(user, product);
		if (existingCartItem != null) {
			existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequest.getQuantity());
			existingCartItem.setPrice(product.getPrice());
			cartItomRepository.save(existingCartItem);
		} else {
			CartItem cartItem = new CartItem();
			cartItem.setPrice(product.getPrice());
			cartItem.setProduct(product);
			cartItem.setUser(user);
			cartItem.setQuantity(cartItemRequest.getQuantity());
			cartItomRepository.save(cartItem);
		}
		return true;
	}

	@Override
	public boolean removeFormCart(String userId, String productId) {
		Optional<Product> productOpt = productRepository.findById(Long.valueOf(productId));
		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
		if (userOpt.isPresent() && productOpt.isPresent()) {
			cartItomRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
			return true;
		}

		return false;
	}

	@Override
	public List<CartItem> getCartItem(String userId) {
		return userRepository.findById(Long.valueOf(userId)).map(user -> cartItomRepository.findByUser(user)).get();
	}

	@Override
	public void clearCart(String userId) {
		// TODO Auto-generated method stub
		
	}
}
