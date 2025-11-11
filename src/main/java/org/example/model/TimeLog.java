package org.example.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "timelogs")
public class TimeLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "task_id", referencedColumnName = "task_id", nullable = false)
    private Task task;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User user;

    private LocalDate logDate;

    @Column(precision = 5, scale = 2)
    private BigDecimal hoursLogged;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime loggedAt = LocalDateTime.now();

    // No-args constructor (for Hibernate)
    public TimeLog() {
    }

    // All-args constructor
    public TimeLog(Long logId, Task task, User user, LocalDate logDate, BigDecimal hoursLogged, String description, LocalDateTime loggedAt) {
        this.logId = logId;
        this.task = task;
        this.user = user;
        this.logDate = logDate;
        this.hoursLogged = hoursLogged;
        this.description = description;
        this.loggedAt = loggedAt;
    }

    // Getters and Setters
    public Long getLogId() {
        return logId;
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getLogDate() {
        return logDate;
    }

    public void setLogDate(LocalDate logDate) {
        this.logDate = logDate;
    }

    public BigDecimal getHoursLogged() {
        return hoursLogged;
    }

    public void setHoursLogged(BigDecimal hoursLogged) {
        this.hoursLogged = hoursLogged;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getLoggedAt() {
        return loggedAt;
    }

    public void setLoggedAt(LocalDateTime loggedAt) {
        this.loggedAt = loggedAt;
    }
}
