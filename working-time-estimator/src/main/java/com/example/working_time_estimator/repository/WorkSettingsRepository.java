package com.example.working_time_estimator.repository;

import com.example.working_time_estimator.model.WorkSettings;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WorkSettingsRepository extends MongoRepository<WorkSettings, String> {
}
