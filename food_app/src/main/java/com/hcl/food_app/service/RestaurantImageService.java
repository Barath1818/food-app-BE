package com.hcl.food_app.service;

import org.springframework.web.multipart.MultipartFile;
import com.hcl.food_app.DTO.RestaurantImageDTO;

import java.util.List;

public interface RestaurantImageService {
    void uploadImages(Long restaurantId, List<MultipartFile> images);
    void deleteImage(Long imageId);
    void updateImage(Long imageId, MultipartFile newImage);
    List<RestaurantImageDTO> getImagesByRestaurantId(Long restaurantId);
}
