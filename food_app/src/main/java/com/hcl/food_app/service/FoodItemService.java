package com.hcl.food_app.service;

import com.hcl.food_app.DTO.FoodItemDTO;
import java.util.List;

public interface FoodItemService {
    FoodItemDTO createFoodItem(FoodItemDTO foodItemDTO);
    FoodItemDTO getFoodItemById(Long id);
    List<FoodItemDTO> getAllFoodItems();
    List<FoodItemDTO> getFoodItemsByRestaurantId(Long restaurantId);
    FoodItemDTO updateFoodItem(Long id, FoodItemDTO foodItemDTO);
    void deleteFoodItem(Long id);
}
