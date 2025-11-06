package com.hcl.food_app.service;


import com.hcl.food_app.entity.FoodImage;
import com.hcl.food_app.entity.FoodItem;
import com.hcl.food_app.repository.FoodImageRepository;
import com.hcl.food_app.repository.FoodItemRepository;
import com.hcl.food_app.service.FoodImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class FoodImageServiceImpl implements FoodImageService {

    @Autowired
    private FoodImageRepository foodImageRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    private final String uploadDir = "uploads/images/";

    @Override
    public void uploadImages(Long foodItemId, List<MultipartFile> images) {
        FoodItem foodItem = foodItemRepository.findById(foodItemId)
                .orElseThrow(() -> new RuntimeException("Food item not found"));

        for (MultipartFile image : images) {
        	String safeName = image.getOriginalFilename().replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
        	String fileName = UUID.randomUUID() + "_" + safeName;

			String uploadPath = System.getProperty("user.dir") + File.separator + "uploads" + File.separator + "images" + File.separator;
			File file = new File(uploadPath + fileName);
			file.getParentFile().mkdirs(); // Create directories if missing

            try {
                System.out.println("Saving image to: " + file.getAbsolutePath());
                image.transferTo(file);
            } catch (IOException e) {
            	e.printStackTrace();
                throw new RuntimeException("Failed to save image", e);
            }

            FoodImage foodImage = new FoodImage(null, "/images/" + fileName, foodItem);
            foodImageRepository.save(foodImage);
        }
    }

    @Override
    public void deleteImage(Long imageId) {
        FoodImage image = foodImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        foodImageRepository.delete(image);

        File file = new File(uploadDir + image.getImageUrl().replace("/images/", ""));
        if (file.exists()) {
            file.delete();
        }
    }

    @Override
    public void updateImage(Long imageId, MultipartFile newImage) {
        FoodImage image = foodImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));

        deleteImage(imageId); // delete old image

        String fileName = UUID.randomUUID() + "_" + newImage.getOriginalFilename();
        File file = new File(uploadDir + fileName);
        file.getParentFile().mkdirs();
        try {
            newImage.transferTo(file);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save new image", e);
        }

        image.setImageUrl("/images/" + fileName);
        foodImageRepository.save(image);
    }
}