package com.hcl.food_app.service;

import java.util.List;

import com.hcl.food_app.DTO.UserDTO;

public interface UserService {
    UserDTO create(UserDTO dto);
    List<UserDTO> getAll();
    UserDTO getById(Long id);
    UserDTO update(Long id, UserDTO dto);
    void delete(Long id);
}
