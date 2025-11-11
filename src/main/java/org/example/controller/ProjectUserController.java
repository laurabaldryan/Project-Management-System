package org.example.controller;

import org.example.model.ProjectUser;
import org.example.model.ProjectUserId;
import org.example.service.ProjectUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projectusers")
//@RequiredArgsConstructor
public class ProjectUserController {

    private final ProjectUserService projectUserService;

    public ProjectUserController(ProjectUserService projectUserService) {
        this.projectUserService = projectUserService;
    }

    @GetMapping
    public List<ProjectUser> getAllProjectUsers() {
        return projectUserService.getAllProjectUsers();
    }

    @GetMapping("/{userId}/{projectId}")
    public ResponseEntity<ProjectUser> getProjectUserById(@PathVariable Long userId, @PathVariable Long projectId) {
        ProjectUserId id = new ProjectUserId(userId, projectId);
        return projectUserService.getProjectUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectUser createProjectUser(@RequestBody ProjectUser projectUser) {
        return projectUserService.saveProjectUser(projectUser);
    }

    @DeleteMapping("/{userId}/{projectId}")
    public ResponseEntity<Void> deleteProjectUser(@PathVariable Long userId, @PathVariable Long projectId) {
        ProjectUserId id = new ProjectUserId(userId, projectId);
        projectUserService.deleteProjectUser(id);
        return ResponseEntity.noContent().build();
    }
}
