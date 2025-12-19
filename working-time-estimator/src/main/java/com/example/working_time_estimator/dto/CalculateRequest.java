package com.example.working_time_estimator.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CalculateRequest {
    private LocalDateTime startDateTime;
}
