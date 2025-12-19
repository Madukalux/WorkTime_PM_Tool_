package com.example.working_time_estimator.dto;

import com.example.working_time_estimator.model.Role;
import lombok.Getter;

@Getter
public class LoginResponse {
    private final String username;
    private final String role;

    public LoginResponse(String username, Role role) {
        this.username = username;
        this.role = role.name();
    }

}
