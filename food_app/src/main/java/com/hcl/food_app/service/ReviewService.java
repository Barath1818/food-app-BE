package com.hcl.food_app.service;

import com.hcl.food_app.DTO.ReviewDTO;
import com.hcl.food_app.entity.Review;

import java.util.List;

public interface ReviewService {
    Review createReview(String email, ReviewDTO reviewDTO);
    List<Review> getAllReviews();
    List<Review> getReviewsByRestaurantId(Long restaurantId);
    List<Review> getReviewsByFoodItemId(Long foodItemId);
}