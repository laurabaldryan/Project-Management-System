package org.example.model;

import java.io.Serializable;
import java.util.Objects;

public class ProjectUserId implements Serializable {

    private Long userId;
    private Long projectId;

    // No-args constructor (needed by Hibernate)
    public ProjectUserId() {
    }

    // All-args constructor
    public ProjectUserId(Long userId, Long projectId) {
        this.userId = userId;
        this.projectId = projectId;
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

    // equals() and hashCode() are **required** for @IdClass!

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProjectUserId)) return false;
        ProjectUserId that = (ProjectUserId) o;
        return Objects.equals(getUserId(), that.getUserId()) &&
                Objects.equals(getProjectId(), that.getProjectId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getUserId(), getProjectId());
    }
}
