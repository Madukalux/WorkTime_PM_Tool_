package com.example.working_time_estimator.controller;

import com.example.working_time_estimator.model.WorkSettings;
import com.example.working_time_estimator.service.SettingsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/settings")
public class SettingsController {

    private final SettingsService settingsService;

    public SettingsController(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @PostMapping
    public WorkSettings save(@RequestBody WorkSettings settings) {
        return settingsService.save(settings);
    }

    @GetMapping
    public WorkSettings get() {
        return settingsService.get();
    }
}