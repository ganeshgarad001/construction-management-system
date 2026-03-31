package com.example.construction.dto;

import com.example.construction.model.Role;

public class LoginResponse {

    private Long userId;
    private String username;
    private Role role;
    private String message;

    public LoginResponse(Long userId, String username, Role role, String message) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }

    public String getMessage() {
        return message;
    }
}
