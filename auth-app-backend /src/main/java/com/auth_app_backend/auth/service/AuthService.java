package com.auth_app_backend.auth.service;

import com.auth_app_backend.auth.dto.LoginRequest;
import com.auth_app_backend.auth.dto.LoginResponse;

public interface AuthService {

    public LoginResponse login(LoginRequest loginRequest);
}
