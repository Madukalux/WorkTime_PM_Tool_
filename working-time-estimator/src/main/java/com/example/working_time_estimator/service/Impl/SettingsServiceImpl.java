package com.example.working_time_estimator.service.Impl;

import com.example.working_time_estimator.model.WorkSettings;
import com.example.working_time_estimator.repository.WorkSettingsRepository;
import com.example.working_time_estimator.service.SettingsService;
import org.springframework.stereotype.Service;

@Service
public class SettingsServiceImpl implements SettingsService {

    private final WorkSettingsRepository repository;

    public SettingsServiceImpl(WorkSettingsRepository repository) {
        this.repository = repository;
    }

    @Override
    public WorkSettings save(WorkSettings settings) {
        return repository.save(settings);
    }

    @Override
    public WorkSettings get() {
        return repository.findAll().stream().findFirst().orElse(null);
    }
}
