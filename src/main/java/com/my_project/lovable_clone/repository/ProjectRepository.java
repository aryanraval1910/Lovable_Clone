package com.my_project.lovable_clone.repository;


import com.my_project.lovable_clone.entity.Project;
import com.my_project.lovable_clone.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("""
             SELECT p from Project p
             WHERE p.deletedAt is NULL
             AND p.owner.id = :userId
             ORDER BY p.updatedAt DESC
            """
    )
    List<Project> findAllAccessibleByUser(@Param("userId") Long userId);

    @Query("""
            SELECT p from Project p
            LEFT JOIN FETCH p.owner
            WHERE p.id=:projectId
            AND p.deletedAt is NULL
            AND p.owner.id = :userId
            """)
    Optional<Project> findAccessibleProjectById(@Param("projectId") Long projectId,
                                                @Param("userId") Long userId);
}
