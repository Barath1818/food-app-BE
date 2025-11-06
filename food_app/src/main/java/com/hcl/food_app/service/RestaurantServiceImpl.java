package com.hcl.food_app.service;


import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.hcl.food_app.DTO.RestaurantDTO;
import com.hcl.food_app.entity.Restaurant;
import com.hcl.food_app.exception.ResourceNotFoundException;
import com.hcl.food_app.repository.RestaurantRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final ModelMapper modelMapper;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository, ModelMapper modelMapper) {
        this.restaurantRepository = restaurantRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public RestaurantDTO create(RestaurantDTO dto) {
        Restaurant r = modelMapper.map(dto, Restaurant.class);
        Restaurant saved = restaurantRepository.save(r);
        return modelMapper.map(saved, RestaurantDTO.class);
    }

    @Override
    public List<RestaurantDTO> getAll() {
        return restaurantRepository.findAll().stream()
                .map(r -> modelMapper.map(r, RestaurantDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public RestaurantDTO getById(Long id) {
        Restaurant r = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + id));
        return modelMapper.map(r, RestaurantDTO.class);
    }

    @Override
    public RestaurantDTO update(Long id, RestaurantDTO dto) {
        Restaurant r = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + id));
        r.setName(dto.getName());
        r.setAddress(dto.getAddress());
        r.setContactNumber(dto.getContactNumber());
        r.setMainImageUrl(dto.getMainImageUrl());
        Restaurant updated = restaurantRepository.save(r);
        return modelMapper.map(updated, RestaurantDTO.class);
    }

    @Override
    public void delete(Long id) {
        Restaurant r = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + id));
        restaurantRepository.delete(r);
    }
}
