package com.cart.microservocestream.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cart.microservocestream.entity.CartItem;

@Repository
public interface CartItomRepository extends JpaRepository<CartItem, Long> {
	CartItem findByUserIdAndProductId(String userId, String productId);

	void deleteByUserIdAndProductId(String userId, String productId);

	List<CartItem> findByUserId(String userId);
}
