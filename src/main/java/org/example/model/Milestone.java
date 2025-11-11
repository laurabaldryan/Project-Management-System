package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "milestones")
public class Milestone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long milestoneId; // SERIAL PRIMARY KEY

    @ManyToOne(optional = false)
    @JoinColumn(name = "project_id", referencedColumnName = "project_id", nullable = false)
    private Project project;  // FK to Project (NOT NULL)

    @Column(nullable = false, length = 100)
    private String name;     // VARCHAR(100) NOT NULL

    private LocalDate dueDate;  // DATE

    @Column(columnDefinition = "TEXT")
    private String description; // TEXT

    @Column(length = 50)
    private String status;      // VARCHAR(50)

    private LocalDate reachedOn; // DATE

    private LocalDateTime createdAt = LocalDateTime.now();  // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    private LocalDateTime updatedAt = LocalDateTime.now();  // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    // No-args constructor (required by Hibernate)
    public Milestone() {
    }

    // All-args constructor
    public Milestone(Long milestoneId, Project project, String name, LocalDate dueDate,
                     String description, String status, LocalDate reachedOn,
                     LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.milestoneId = milestoneId;
        this.project = project;
        this.name = name;
        this.dueDate = dueDate;
        this.description = description;
        this.status = status;
        this.reachedOn = reachedOn;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters

    public Long getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(Long milestoneId) {
        this.milestoneId = milestoneId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getReachedOn() {
        return reachedOn;
    }

    public void setReachedOn(LocalDate reachedOn) {
        this.reachedOn = reachedOn;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
