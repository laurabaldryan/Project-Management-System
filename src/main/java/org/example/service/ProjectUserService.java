package org.example.service;

import org.example.model.ProjectUser;
import org.example.model.ProjectUserId;
import org.example.repository.ProjectUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
//RequiredArgsConstructor
public class ProjectUserService {

    private final ProjectUserRepository projectUserRepository;

    public ProjectUserService(ProjectUserRepository projectUserRepository) {
        this.projectUserRepository = projectUserRepository;
    }

    public List<ProjectUser> getAllProjectUsers() {
        return projectUserRepository.findAll();
    }

    public Optional<ProjectUser> getProjectUserById(ProjectUserId id) {
        return projectUserRepository.findById(id);
    }

    public ProjectUser saveProjectUser(ProjectUser projectUser) {
        return projectUserRepository.save(projectUser);
    }

    public void deleteProjectUser(ProjectUserId id) {
        projectUserRepository.deleteById(id);
    }
}
