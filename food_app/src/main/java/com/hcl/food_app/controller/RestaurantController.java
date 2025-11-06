package com.hcl.food_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hcl.food_app.DTO.RestaurantDTO;
import com.hcl.food_app.service.FileStorageService;
import com.hcl.food_app.service.RestaurantService;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
 
    @Autowired
    private FileStorageService fileService;
 
    @Autowired
    private RestaurantService restaurantService;
    
    @PostMapping(value = "/api/restaurants", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<RestaurantDTO> createRestaurant(
        @RequestParam String name,
        @RequestParam String address,
        @RequestParam String phoneNumber,
        @RequestParam MultipartFile image
    ) {
        String imageUrl = fileService.uploadFile(image);

        RestaurantDTO dto = new RestaurantDTO();
        dto.setName(name);
        dto.setAddress(address);
        dto.setContactNumber(phoneNumber);
        dto.setMainImageUrl(imageUrl);

        RestaurantDTO restaurant = restaurantService.create(dto);
        return ResponseEntity.ok(restaurant);
    }
    
 
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {
        String imageUrl = fileService.uploadFile(file);
        return ResponseEntity.ok(imageUrl);
    }
 
 
 
    @GetMapping
    public ResponseEntity<List<RestaurantDTO>> getAll() {
        return ResponseEntity.ok(restaurantService.getAll());
    }


    @PutMapping("/{id}")
    public ResponseEntity<RestaurantDTO> update(@PathVariable Long id, @RequestBody RestaurantDTO dto) {
        return ResponseEntity.ok(restaurantService.update(id, dto));
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
