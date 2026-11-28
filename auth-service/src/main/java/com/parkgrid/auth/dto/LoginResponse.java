package com.parkgrid.auth.dto;

import com.parkgrid.auth.entity.Role;
import com.parkgrid.auth.entity.UserType;

public class LoginResponse {

    private String token;
    private String username;
    private Role role;
    private UserType userType;

    public LoginResponse(String token, String username,
                         Role role, UserType userType) {
        this.token = token;
        this.username = username;
        this.role = role;
        this.userType = userType;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }

    public UserType getUserType() {
        return userType;
    }
}