package com.socialmedia.app.service;

import com.socialmedia.app.dto.auth.AuthResponse;
import com.socialmedia.app.dto.auth.LoginRequest;
import com.socialmedia.app.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
