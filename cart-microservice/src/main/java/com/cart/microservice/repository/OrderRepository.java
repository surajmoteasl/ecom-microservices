package com.cart.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cart.microservice.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
