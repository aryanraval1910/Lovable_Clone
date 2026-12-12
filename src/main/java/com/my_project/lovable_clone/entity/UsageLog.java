package com.my_project.lovable_clone.entity;

import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

// this class object will help us know the movement of the user like what is the usage of token under any project
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class UsageLog {

    Long id;
    User user;
    Project project;

    String action;

    Integer tokensUsed;
    Integer durationMs;

    String metadata; // JSON of {model_used, prompt_used}

    Instant createdAt;

}
