package com.example.working_time_estimator.service;


import com.example.working_time_estimator.model.WorkSettings;

import java.time.LocalDateTime;

public interface TimeCalculationService {

    LocalDateTime calculateEndDate(
            LocalDateTime start,
            double estimateDays,
            WorkSettings settings
    );
}
