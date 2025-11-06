package com.hcl.food_app.controller;


import com.hcl.food_app.service.FoodImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;


import java.util.List;

@RestController
@RequestMapping("/api/food-images")
public class FoodImageController {

    @Autowired
    private FoodImageService foodImageService;


@PostMapping(value = "/upload/{foodItemId}", consumes = "multipart/form-data")
public String uploadImages(
        @PathVariable Long foodItemId,
        @Parameter(description = "List of image files", content = @Content(
                mediaType = "multipart/form-data",
                array = @ArraySchema(schema = @Schema(type = "string", format = "binary"))
        ))
        
        @RequestPart("images") List<MultipartFile> images) {
    foodImageService.uploadImages(foodItemId, images);
    return "Images uploaded successfully";
}

    
//    @PostMapping("/upload/{foodItemId}")
//    public String uploadImages(@PathVariable Long foodItemId,
//                               @RequestPart("images") List<MultipartFile> images,
//                               Authentication authentication) {
//        System.out.println("Authenticated user: " + authentication);
//        foodImageService.uploadImages(foodItemId, images);
//        return "Images uploaded successfully";
//    }


    @DeleteMapping("/delete/{imageId}")
    public String deleteImage(@PathVariable Long imageId) {
        foodImageService.deleteImage(imageId);
        return "Image deleted successfully";
    }

    @PutMapping("/update/{imageId}")
    public String updateImage(@PathVariable Long imageId,
                              @RequestParam("image") MultipartFile newImage) {
        foodImageService.updateImage(imageId, newImage);
        return "Image updated successfully";
    }
}