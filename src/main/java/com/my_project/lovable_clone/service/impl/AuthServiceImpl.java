package com.my_project.lovable_clone.service.impl;

import com.my_project.lovable_clone.dto.auth.AuthResponse;
import com.my_project.lovable_clone.dto.auth.LoginRequest;
import com.my_project.lovable_clone.dto.auth.SignupRequest;
import com.my_project.lovable_clone.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignupRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        return null;
    }
}
