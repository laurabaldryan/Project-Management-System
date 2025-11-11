package org.example.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private Long taskId;  // SERIAL PRIMARY KEY

    @ManyToOne(optional = false)
    @JoinColumn(name = "project_id", referencedColumnName = "project_id", nullable = false)
    private Project project;  // NOT NULL FK to projects

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description; // TEXT NOT NULL

    @ManyToOne
    @JoinColumn(name = "assigned_to", referencedColumnName = "user_id")
    private User assignedTo; // FK to users (nullable)

    @Column(length = 50)
    private String statusPriority; // VARCHAR(50)

    private LocalDate dueDate;     // DATE
    private LocalDate startDate;   // DATE
    private LocalDate completionDate; // DATE

    @Column(precision = 5, scale = 2)
    private BigDecimal estimatedHours; // NUMERIC(5,2)

    @Column(precision = 5, scale = 2)
    private BigDecimal actualHours;    // NUMERIC(5,2)

    @Column(nullable = false)
    private boolean isBlocked = false; // BOOLEAN DEFAULT FALSE

    @Column(columnDefinition = "TEXT")
    private String blockerReason;      // TEXT

    private LocalDateTime createdAt = LocalDateTime.now(); // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    private LocalDateTime updatedAt = LocalDateTime.now(); // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    // No-args constructor (needed by Hibernate)
    public Task() {
    }

    // All-args constructor
    public Task(Long taskId, Project project, String description, User assignedTo, String statusPriority,
                LocalDate dueDate, LocalDate startDate, LocalDate completionDate, BigDecimal estimatedHours,
                BigDecimal actualHours, boolean isBlocked, String blockerReason,
                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.taskId = taskId;
        this.project = project;
        this.description = description;
        this.assignedTo = assignedTo;
        this.statusPriority = statusPriority;
        this.dueDate = dueDate;
        this.startDate = startDate;
        this.completionDate = completionDate;
        this.estimatedHours = estimatedHours;
        this.actualHours = actualHours;
        this.isBlocked = isBlocked;
        this.blockerReason = blockerReason;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getStatusPriority() {
        return statusPriority;
    }

    public void setStatusPriority(String statusPriority) {
        this.statusPriority = statusPriority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(LocalDate completionDate) {
        this.completionDate = completionDate;
    }

    public BigDecimal getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(BigDecimal estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public BigDecimal getActualHours() {
        return actualHours;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public String getBlockerReason() {
        return blockerReason;
    }

    public void setBlockerReason(String blockerReason) {
        this.blockerReason = blockerReason;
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
