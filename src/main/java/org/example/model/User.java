package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String lastName;   // NOT NULL, VARCHAR(50)

    @Column(nullable = false, unique = true, length = 100)
    private String email;      // UNIQUE NOT NULL, VARCHAR(100)

    @Column(length = 50)
    private String role;       // Nullable, VARCHAR(50)

    @Column(name = "password_hash", nullable = false)
    private String password;   // Maps to password_hash TEXT NOT NULL

    @Column(length = 20)
    private String phoneNumber; // Nullable, VARCHAR(20)

    private String profilePicture; // Nullable, TEXT

    @Column(nullable = false)
    private boolean isActive = true; // BOOLEAN DEFAULT TRUE

    private LocalDateTime lastLogin; // TIMESTAMP

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now(); // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now(); // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    // No-args constructor (needed by Hibernate)
    public User() {
    }

    // All-args constructor (for your usage)
    public User(Long userId, String firstName, String lastName, String email, String role,
                String password, String phoneNumber, String profilePicture, boolean isActive,
                LocalDateTime lastLogin, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.profilePicture = profilePicture;
        this.isActive = isActive;
        this.lastLogin = lastLogin;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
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
