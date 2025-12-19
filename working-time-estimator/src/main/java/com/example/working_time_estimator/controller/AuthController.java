package com.example.working_time_estimator.controller;

import com.example.working_time_estimator.dto.LoginRequest;
import com.example.working_time_estimator.dto.LoginResponse;
import com.example.working_time_estimator.model.User;
import com.example.working_time_estimator.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        // Check password manually (plain text for assignment)
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Return minimal info to frontend
        return new LoginResponse(user.getUsername(), user.getRole());
    }
}
