package com.hcl.food_app.service;

import com.hcl.food_app.DTO.ReviewDTO;
import com.hcl.food_app.entity.*;
import com.hcl.food_app.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired private ReviewRepository reviewRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private FoodItemRepository foodItemRepository;
    @Autowired private OrderRepository orderRepository;

    @Override
    public Review createReview(String email, ReviewDTO reviewDTO) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        FoodItem foodItem = foodItemRepository.findById(reviewDTO.getFoodItemId())
                .orElseThrow(() -> new RuntimeException("Food item not found"));

        // ✅ Check if user has ordered this food item
        boolean hasOrdered = orderRepository.findByUser(user).stream()
                .flatMap(order -> order.getOrderItems().stream())
                .anyMatch(item -> item.getProduct().getFoodItemId().equals(reviewDTO.getFoodItemId()));

        if (!hasOrdered) {
            throw new RuntimeException("User has not ordered this food item.");
        }

        Review review = new Review();
        review.setRating(reviewDTO.getRating());
        review.setComment(reviewDTO.getComment());
        review.setUser(user);
        review.setFoodItem(foodItem);
        review.setRestaurant(foodItem.getRestaurant()); // assuming FoodItem has a restaurant

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public List<Review> getReviewsByRestaurantId(Long restaurantId) {
        return reviewRepository.findByRestaurantRestaurantId(restaurantId);
    }

    @Override
    public List<Review> getReviewsByFoodItemId(Long foodItemId) {
        return reviewRepository.findByFoodItemFoodItemId(foodItemId);
    }
}
