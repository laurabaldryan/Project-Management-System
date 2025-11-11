package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_user")
@IdClass(ProjectUserId.class)
public class ProjectUser {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Id
    @Column(name = "project_id")
    private Long projectId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", insertable = false, updatable = false)
    private Project project;

    @Column(length = 50)
    private String roleInProject;

    private LocalDateTime joinedAt = LocalDateTime.now();

    private LocalDateTime lastActive;

    // No-args constructor (required by Hibernate)
    public ProjectUser() {
    }

    // All-args constructor
    public ProjectUser(Long userId, Long projectId, User user, Project project,
                       String roleInProject, LocalDateTime joinedAt, LocalDateTime lastActive) {
        this.userId = userId;
        this.projectId = projectId;
        this.user = user;
        this.project = project;
        this.roleInProject = roleInProject;
        this.joinedAt = joinedAt;
        this.lastActive = lastActive;
    }

    // Getters and Setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getRoleInProject() {
        return roleInProject;
    }

    public void setRoleInProject(String roleInProject) {
        this.roleInProject = roleInProject;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }

    public LocalDateTime getLastActive() {
        return lastActive;
    }

    public void setLastActive(LocalDateTime lastActive) {
        this.lastActive = lastActive;
    }
}
