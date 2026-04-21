package com.cart.microservocestream.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cart.microservocestream.dto.CartItemRequest;
import com.cart.microservocestream.entity.CartItem;
import com.cart.microservocestream.service.CartService;

@RestController
@RequestMapping("/stream/api/cart")
public class CartController {
	private final CartService cartService;

	public CartController(CartService cartService) {
		super();
		this.cartService = cartService;
	}

	@PostMapping
	public ResponseEntity<String> addToCart(@RequestHeader("x-user-id") String userId,
			@RequestBody CartItemRequest cartItemRequest) {
		boolean cartItemAdded = cartService.addToCart(userId, cartItemRequest);
		if (cartItemAdded) {
			return new ResponseEntity<String>("added in cart", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<String>("failed to add in cart", HttpStatus.BAD_REQUEST);

		}
	}

	@DeleteMapping("/{productId}")
	public ResponseEntity<String> removeFromCart(@RequestHeader("x-user-id") String userId,
			@PathVariable String productId) {
		boolean ItemDeleted = cartService.removeFormCart(userId, productId);
		if (ItemDeleted) {
			return new ResponseEntity<String>("DELETED cart item", HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<String>("Not found", HttpStatus.NOT_FOUND);

		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<CartItem>> getAllCartItem(@RequestHeader("x-user-id") String userId) {
		List<CartItem> cartItems = cartService.getCartItem(userId);
		return new ResponseEntity<List<CartItem>>(cartItems, HttpStatus.OK);
	}
}
