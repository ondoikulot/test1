package com.example.auth.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "auth_users")
public class AuthEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String role;

    @Column(name = "created_datetime")
    private java.time.LocalDateTime createdDateTime;

    @Column(name = "last_login_datetime")
    private java.time.LocalDateTime lastLoginDateTime;

    public AuthEntity() {}

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public java.time.LocalDateTime getCreatedDateTime() { return createdDateTime; }
    public void setCreatedDateTime(java.time.LocalDateTime createdDateTime) { this.createdDateTime = createdDateTime; }
    public java.time.LocalDateTime getLastLoginDateTime() { return lastLoginDateTime; }
    public void setLastLoginDateTime(java.time.LocalDateTime lastLoginDateTime) { this.lastLoginDateTime = lastLoginDateTime; }
}
