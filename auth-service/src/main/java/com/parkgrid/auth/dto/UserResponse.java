package com.parkgrid.auth.dto;

import java.time.LocalDateTime;

import com.parkgrid.auth.entity.Role;
import com.parkgrid.auth.entity.UserType;

public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private Role role;
    private UserType userType;
    private LocalDateTime createdAt;

    public UserResponse(Long id, String username, String email,
                        Role role, UserType userType,
                        LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.userType = userType;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public UserType getUserType() {
        return userType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}