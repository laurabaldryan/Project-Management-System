package org.example.repository;

import org.example.model.ProjectUser;
import org.example.model.ProjectUserId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectUserRepository extends JpaRepository<ProjectUser, ProjectUserId> {
}
