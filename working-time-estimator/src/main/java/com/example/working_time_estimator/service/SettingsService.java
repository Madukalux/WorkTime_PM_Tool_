package com.example.working_time_estimator.service;

import com.example.working_time_estimator.model.WorkSettings;

public interface SettingsService {
    WorkSettings save(WorkSettings settings);
    WorkSettings get();
}
