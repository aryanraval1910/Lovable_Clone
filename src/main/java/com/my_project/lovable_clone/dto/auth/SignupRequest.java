package com.my_project.lovable_clone.dto.auth;

public record SignupRequest(
        String name,
        String email,
        String password
) {
}
