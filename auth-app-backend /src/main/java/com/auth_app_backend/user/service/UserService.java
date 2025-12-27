package com.auth_app_backend.user.service;

import com.auth_app_backend.user.dto.UserRequestDTO;
import com.auth_app_backend.user.dto.UserResponseDTO;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    UserResponseDTO getUserByEmail(String email);

    UserResponseDTO getUserById(UUID userId);

    List<UserResponseDTO> getAllUsers();

    void deleteUserById(UUID id);
}
