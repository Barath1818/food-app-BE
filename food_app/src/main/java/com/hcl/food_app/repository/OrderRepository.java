package com.hcl.food_app.repository;


import com.hcl.food_app.entity.Order;
import com.hcl.food_app.entity.User;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
	List<Order> findByEmail(String email);
	List<Order> findByUser(User user);
	Optional<Order> findByOrderId(Long orderId);
}
