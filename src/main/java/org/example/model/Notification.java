package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;  // SERIAL PRIMARY KEY

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;  // TEXT NOT NULL

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User user;   // FK to users (NOT NULL)

    @Column(length = 50)
    private String type;  // VARCHAR(50)

    @Column(nullable = false)
    private boolean isRead = false; // BOOLEAN DEFAULT FALSE

    private LocalDateTime createdAt = LocalDateTime.now(); // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    private LocalDateTime readAt;   // TIMESTAMP (nullable)

    // No-args constructor
    public Notification() {
    }

    // All-args constructor
    public Notification(Long notificationId, String message, User user, String type,
                        boolean isRead, LocalDateTime createdAt, LocalDateTime readAt) {
        this.notificationId = notificationId;
        this.message = message;
        this.user = user;
        this.type = type;
        this.isRead = isRead;
        this.createdAt = createdAt;
        this.readAt = readAt;
    }

    // Getters and Setters

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(LocalDateTime readAt) {
        this.readAt = readAt;
    }
}
