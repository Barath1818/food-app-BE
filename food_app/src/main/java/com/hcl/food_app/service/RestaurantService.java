package com.hcl.food_app.service;

import java.util.List;

import com.hcl.food_app.DTO.RestaurantDTO;

public interface RestaurantService {
	
    RestaurantDTO create(RestaurantDTO dto);
    List<RestaurantDTO> getAll();
    RestaurantDTO getById(Long id);
    RestaurantDTO update(Long id, RestaurantDTO dto);
    void delete(Long id);
}
 