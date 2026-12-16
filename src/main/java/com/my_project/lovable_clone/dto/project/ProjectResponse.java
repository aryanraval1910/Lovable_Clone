package com.my_project.lovable_clone.dto.project;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.my_project.lovable_clone.dto.auth.UserProfileResponse;

import java.time.Instant;

public record ProjectResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.NON_NULL) UserProfileResponse owner
) {
}
