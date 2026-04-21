package com.cart.microservocestream.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cart.microservocestream.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
