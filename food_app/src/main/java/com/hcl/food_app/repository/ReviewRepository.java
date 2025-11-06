package com.hcl.food_app.repository;

import com.hcl.food_app.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
	List<Review> findByRestaurantRestaurantId(Long restaurantId);
	List<Review> findByFoodItemFoodItemId(Long foodItemId);
}