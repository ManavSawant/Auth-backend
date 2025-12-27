package com.auth_app_backend.auth.service;

import com.auth_app_backend.auth.dto.LoginRequest;
import com.auth_app_backend.auth.dto.LoginResponse;
import com.auth_app_backend.user.model.User;
import com.auth_app_backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new RuntimeException("User not found"));

        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }
        return LoginResponse.builder()
                .email(user.getEmail())
                .username(user.getUsername())
                .token("dummy-token")
                .build();
    }
}
