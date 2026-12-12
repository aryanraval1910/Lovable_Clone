package com.my_project.lovable_clone.repository;

import com.my_project.lovable_clone.entity.Project;
import com.my_project.lovable_clone.entity.ProjectMember;
import com.my_project.lovable_clone.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    @Query("""
            select p from ProjectMember p
            LEFT JOIN FETCH p.project
            LEFT JOIN FETCH p.user
            where p.id.projectId=:projectId
            AND p.acceptedAt IS NOT NULL
            """)
    List<ProjectMember> findByIdProjectId(@Param("projectId") Long projectId);

}
