package com.hcl.food_app.service;

import com.hcl.food_app.DTO.RestaurantImageDTO;
import com.hcl.food_app.entity.Restaurant;
import com.hcl.food_app.entity.RestaurantImage;
import com.hcl.food_app.repository.RestaurantImageRepository;
import com.hcl.food_app.repository.RestaurantRepository;
import com.hcl.food_app.service.RestaurantImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RestaurantImageServiceImpl implements RestaurantImageService {

    @Autowired
    private RestaurantImageRepository restaurantImageRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    private String saveImage(MultipartFile file) {
        // Dummy implementation: In real case, save to file system or cloud and return URL
        return "http://localhost/images/" + file.getOriginalFilename();
    }

    private RestaurantImageDTO convertToDTO(RestaurantImage image) {
        return new RestaurantImageDTO(image.getImageId(), image.getImageUrl(), image.getRestaurant().getRestaurantId());
    }

    @Override
    public void uploadImages(Long restaurantId, List<MultipartFile> images) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        for (MultipartFile image : images) {
            String imageUrl = saveImage(image);
            RestaurantImage restaurantImage = new RestaurantImage(null, imageUrl, restaurant);
            restaurantImageRepository.save(restaurantImage);
        }
    }

    @Override
    public void deleteImage(Long imageId) {
        restaurantImageRepository.deleteById(imageId);
    }

    @Override
    public void updateImage(Long imageId, MultipartFile newImage) {
        RestaurantImage existing = restaurantImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        String newUrl = saveImage(newImage);
        existing.setImageUrl(newUrl);
        restaurantImageRepository.save(existing);
    }

    @Override
    public List<RestaurantImageDTO> getImagesByRestaurantId(Long restaurantId) {
        return restaurantImageRepository.findByRestaurantRestaurantId(restaurantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}