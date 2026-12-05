package com.my_project.lovable_clone.service;

import com.my_project.lovable_clone.dto.auth.AuthResponse;
import com.my_project.lovable_clone.dto.auth.LoginRequest;
import com.my_project.lovable_clone.dto.auth.SignupRequest;
import org.jspecify.annotations.Nullable;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest loginRequest);
}
