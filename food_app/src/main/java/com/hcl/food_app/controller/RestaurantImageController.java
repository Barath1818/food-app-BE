package com.hcl.food_app.controller;

import com.hcl.food_app.DTO.RestaurantImageDTO;
import com.hcl.food_app.service.RestaurantImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/restaurant-images")
public class RestaurantImageController {

    @Autowired
    private RestaurantImageService restaurantImageService;

    @PostMapping(value = "/upload/{restaurantId}", consumes = "multipart/form-data")
    public String uploadImages(@PathVariable Long restaurantId,
                               @RequestPart("images") List<MultipartFile> images) {
        restaurantImageService.uploadImages(restaurantId, images);
        return "Images uploaded successfully";
    }

    @DeleteMapping("/delete/{imageId}")
    public String deleteImage(@PathVariable Long imageId) {
        restaurantImageService.deleteImage(imageId);
        return "Image deleted successfully";
    }

    @PutMapping(value = "/update/{imageId}", consumes = "multipart/form-data")
    public String updateImage(@PathVariable Long imageId,
                              @RequestPart("image") MultipartFile newImage) {
        restaurantImageService.updateImage(imageId, newImage);
        return "Image updated successfully";
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<RestaurantImageDTO> getImagesByRestaurant(@PathVariable Long restaurantId) {
        return restaurantImageService.getImagesByRestaurantId(restaurantId);
    }
}
