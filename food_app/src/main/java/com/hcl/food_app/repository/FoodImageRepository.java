package com.hcl.food_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.food_app.entity.FoodImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodImageRepository extends JpaRepository<FoodImage, Long> {
    List<FoodImage> findByFoodItem_FoodItemId(Long foodItemId);
}