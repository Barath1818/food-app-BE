package com.hcl.food_app.service;

import com.hcl.food_app.DTO.FoodItemDTO;
import com.hcl.food_app.entity.FoodItem;
import com.hcl.food_app.entity.Restaurant;
import com.hcl.food_app.repository.FoodItemRepository;
import com.hcl.food_app.repository.RestaurantRepository;
import com.hcl.food_app.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoodItemServiceImpl implements FoodItemService {

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    private FoodItemDTO convertToDTO(FoodItem foodItem) {
        return new FoodItemDTO(
            foodItem.getFoodItemId(),
            foodItem.getName(),
            foodItem.getDescription(),
            foodItem.getPrice(),
            foodItem.getRestaurant().getRestaurantId(),
            foodItem.getQuantity()
        );
    }


    private FoodItem convertToEntity(FoodItemDTO dto) {
        Restaurant restaurant = restaurantRepository.findById(dto.getRestaurantId())
            .orElseThrow(() -> new RuntimeException("Restaurant not found"));
        return new FoodItem(dto.getFoodItemId(), dto.getName(), dto.getDescription(), dto.getPrice(), restaurant, dto.getQuantity());
    }


    @Override
    public FoodItemDTO createFoodItem(FoodItemDTO dto) {
        FoodItem foodItem = convertToEntity(dto);
        return convertToDTO(foodItemRepository.save(foodItem));
    }

    @Override
    public FoodItemDTO getFoodItemById(Long id) {
        return foodItemRepository.findById(id)
                .map(this::convertToDTO)
                .orElseThrow(() -> new RuntimeException("Food item not found"));
    }

    @Override
    public List<FoodItemDTO> getAllFoodItems() {
        return foodItemRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<FoodItemDTO> getFoodItemsByRestaurantId(Long restaurantId) {
        return foodItemRepository.findByRestaurantRestaurantId(restaurantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FoodItemDTO updateFoodItem(Long id, FoodItemDTO dto) {
        FoodItem existing = foodItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food item not found"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setQuantity(dto.getQuantity());
        return convertToDTO(foodItemRepository.save(existing));
    }

    @Override
    public void deleteFoodItem(Long id) {
        foodItemRepository.deleteById(id);
    }
}
