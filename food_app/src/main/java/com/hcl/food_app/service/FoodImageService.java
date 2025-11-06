package com.hcl.food_app.service;



import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FoodImageService {
    void uploadImages(Long foodItemId, List<MultipartFile> images);
    void deleteImage(Long imageId);
    void updateImage(Long imageId, MultipartFile newImage);
}
