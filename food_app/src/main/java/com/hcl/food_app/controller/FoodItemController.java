package com.hcl.food_app.controller;

import com.hcl.food_app.DTO.FoodItemDTO;
import com.hcl.food_app.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {

    @Autowired
    private FoodItemService foodItemService;

    @PostMapping
    public FoodItemDTO createFoodItem(@RequestBody FoodItemDTO dto) {
        return foodItemService.createFoodItem(dto);
    }

    @GetMapping("/{id}")
    public FoodItemDTO getFoodItemById(@PathVariable Long id) {
        return foodItemService.getFoodItemById(id);
    }

    @GetMapping
    public List<FoodItemDTO> getAllFoodItems() {
        return foodItemService.getAllFoodItems();
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<FoodItemDTO> getFoodItemsByRestaurant(@PathVariable Long restaurantId) {
        return foodItemService.getFoodItemsByRestaurantId(restaurantId);
    }

    @PutMapping("/{id}")
    public FoodItemDTO updateFoodItem(@PathVariable Long id, @RequestBody FoodItemDTO dto) {
        return foodItemService.updateFoodItem(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable Long id) {
        foodItemService.deleteFoodItem(id);
    }
}
