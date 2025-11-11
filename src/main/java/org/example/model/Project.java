package org.example.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Long projectId;  // SERIAL PRIMARY KEY

    @Column(nullable = false, length = 100)
    private String title;    // VARCHAR(100) NOT NULL

    @Column(columnDefinition = "TEXT")
    private String description; // TEXT

    private LocalDate startDate; // DATE

    private LocalDate endDate;   // DATE

    private LocalDate deadline;  // DATE

    @Column(length = 50)
    private String status;       // VARCHAR(50)

    @Column(precision = 12, scale = 2)
    private BigDecimal budgetEstimate; // NUMERIC(12,2)

    @Column(precision = 12, scale = 2)
    private BigDecimal budgetUsed;     // NUMERIC(12,2)

    @Column(precision = 5, scale = 2)
    private BigDecimal progressPercent; // NUMERIC(5,2)

    @Column(length = 20)
    private String priorityLevel;      // VARCHAR(20)

    @ManyToOne
    @JoinColumn(name = "created_by", referencedColumnName = "user_id")
    private User createdBy; // Foreign Key to USERS(user_id)

    private LocalDateTime createdAt = LocalDateTime.now();  // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    private LocalDateTime updatedAt = LocalDateTime.now();  // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    // No-args constructor
    public Project() {
    }

    // All-args constructor
    public Project(Long projectId, String title, String description, LocalDate startDate,
                   LocalDate endDate, LocalDate deadline, String status, BigDecimal budgetEstimate,
                   BigDecimal budgetUsed, BigDecimal progressPercent, String priorityLevel,
                   User createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.projectId = projectId;
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.deadline = deadline;
        this.status = status;
        this.budgetEstimate = budgetEstimate;
        this.budgetUsed = budgetUsed;
        this.progressPercent = progressPercent;
        this.priorityLevel = priorityLevel;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getBudgetEstimate() {
        return budgetEstimate;
    }

    public void setBudgetEstimate(BigDecimal budgetEstimate) {
        this.budgetEstimate = budgetEstimate;
    }

    public BigDecimal getBudgetUsed() {
        return budgetUsed;
    }

    public void setBudgetUsed(BigDecimal budgetUsed) {
        this.budgetUsed = budgetUsed;
    }

    public BigDecimal getProgressPercent() {
        return progressPercent;
    }

    public void setProgressPercent(BigDecimal progressPercent) {
        this.progressPercent = progressPercent;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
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
