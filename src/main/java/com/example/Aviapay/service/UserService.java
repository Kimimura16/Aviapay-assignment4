package com.example.Aviapay.service;

import com.example.Aviapay.model.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO create(UserDTO dto);
    UserDTO getById(Long id);
    List<UserDTO> getAll();
    void deleteById(Long id);
    UserDTO update(Long id, UserDTO dto);
}
