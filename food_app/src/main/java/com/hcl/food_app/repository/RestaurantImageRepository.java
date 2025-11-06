package com.hcl.food_app.repository;

import com.hcl.food_app.entity.RestaurantImage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RestaurantImageRepository extends JpaRepository<RestaurantImage, Long> {
    List<RestaurantImage> findByRestaurantRestaurantId(Long restaurantId);
}