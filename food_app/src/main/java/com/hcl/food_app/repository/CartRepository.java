package com.hcl.food_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hcl.food_app.entity.Cart;
import com.hcl.food_app.entity.User;
import java.util.Optional;
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}