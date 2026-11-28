package com.parkgrid.auth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import com.parkgrid.auth.dto.LoginRequest;
import com.parkgrid.auth.dto.LoginResponse;
import com.parkgrid.auth.dto.UserResponse;
import com.parkgrid.auth.entity.User;
import com.parkgrid.auth.service.AuthService;

import jakarta.validation.Valid;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody User user) {

        User savedUser = authService.register(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getUserType(),
                savedUser.getCreatedAt()
        );
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        return authService.login(
                request.getUsername(),
                request.getPassword()
        );
    }

    @GetMapping("/protected")
    public String protectedEndpoint() {
        return "You are authenticated!";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Welcome Admin!";
    }
}