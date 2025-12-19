package com.example.working_time_estimator.dto;

import lombok.Data;

@Data
public class TaskCreateRequest {
    private String title;
    private String description;
    private String engineerId;
}
