package com.hcl.food_app.controller;

import com.hcl.food_app.DTO.ReviewDTO;
import com.hcl.food_app.entity.Review;
import com.hcl.food_app.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

	 @Autowired
    private ReviewService reviewService;

    @PostMapping
    public ResponseEntity<Review> createReview(@RequestBody ReviewDTO reviewDTO, Principal principal) {
        String email = principal.getName();
   
		Review createdReview = reviewService.createReview(email, reviewDTO);
        return ResponseEntity.ok(createdReview);
    }

    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Review>> getReviewsByRestaurantId(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(reviewService.getReviewsByRestaurantId(restaurantId));
    }

    @GetMapping("/food/{foodItemId}")
    public ResponseEntity<List<Review>> getReviewsByFoodItemId(@PathVariable Long foodItemId) {
        return ResponseEntity.ok(reviewService.getReviewsByFoodItemId(foodItemId));
    }
}