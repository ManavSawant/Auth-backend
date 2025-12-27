package com.auth_app_backend.user.service;

import com.auth_app_backend.user.repository.UserRepository;
import com.auth_app_backend.user.dto.UserRequestDTO;
import com.auth_app_backend.user.dto.UserResponseDTO;
import com.auth_app_backend.user.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements  UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserResponseDTO createUser(UserRequestDTO request) {
        if(userRepository.findByEmail(request.getEmail()).isPresent())
            {
            throw new RuntimeException("Email already exists");
            }
        User user = modelMapper.map(request,User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser,UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found with email: "+email));

        return modelMapper.map(user,UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO getUserById(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found with id: "+userId));

        return modelMapper.map(user,UserResponseDTO.class);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user ->
                        modelMapper.map(user ,UserResponseDTO.class))
                .toList();
    }
    @Override
    public void deleteUserById(UUID id) {
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found with id: "+id));
        userRepository.delete(user);
    }
}
