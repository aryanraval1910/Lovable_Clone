package com.my_project.lovable_clone.entity;

import java.time.Instant;

public class ProjectFile {

    Long id;

    Project project;

    String path;

    String minioObjectKey;

    Instant createdAt;

    Instant deletedAt;

    User createdBy;

    User updatedBy;
}
