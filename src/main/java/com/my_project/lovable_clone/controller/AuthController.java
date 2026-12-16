package com.my_project.lovable_clone.controller;

import com.my_project.lovable_clone.dto.auth.AuthResponse;
import com.my_project.lovable_clone.dto.auth.LoginRequest;
import com.my_project.lovable_clone.dto.auth.SignupRequest;
import com.my_project.lovable_clone.dto.auth.UserProfileResponse;
import com.my_project.lovable_clone.service.AuthService;
import com.my_project.lovable_clone.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile() {
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }

}
