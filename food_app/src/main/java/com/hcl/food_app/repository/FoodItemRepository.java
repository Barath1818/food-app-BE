package com.hcl.food_app.repository;

import com.hcl.food_app.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByRestaurantRestaurantId(Long restaurantId);
}
