package com.serfinsa.backend.services;

import com.serfinsa.backend.models.dtos.LoginRequest;
import com.serfinsa.backend.models.dtos.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);
    void logout(String token);
}
