package com.my_project.lovable_clone.service;

import com.my_project.lovable_clone.dto.project.ProjectRequest;
import com.my_project.lovable_clone.dto.project.ProjectResponse;
import com.my_project.lovable_clone.dto.project.ProjectSummaryResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects();

    ProjectResponse getProjectById(Long id);

    ProjectResponse createProject(ProjectRequest request);

    ProjectResponse updateProject(Long id, ProjectRequest request);

    void softDelete(Long id);
}
