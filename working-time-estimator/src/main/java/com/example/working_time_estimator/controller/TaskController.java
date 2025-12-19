package com.example.working_time_estimator.controller;

import com.example.working_time_estimator.dto.CalculateRequest;
import com.example.working_time_estimator.dto.EstimateRequest;
import com.example.working_time_estimator.dto.TaskCreateRequest;
import com.example.working_time_estimator.model.Task;
import com.example.working_time_estimator.service.SettingsService;
import com.example.working_time_estimator.service.TaskService;
import com.example.working_time_estimator.service.TimeCalculationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    private final SettingsService settingsService;

    private final TimeCalculationService timeCalculationService;

    public TaskController(TaskService taskService, SettingsService settingsService, TimeCalculationService timeCalculationService) {
        this.taskService = taskService;
        this.settingsService = settingsService;
        this.timeCalculationService = timeCalculationService;
    }

    @PostMapping
    public Task create(@RequestBody TaskCreateRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setEngineerId(request.getEngineerId());
        return taskService.create(task);
    }

    @GetMapping
    public List<Task> getAll() {
        return taskService.getAll();
    }

    @PatchMapping("/{id}/estimate")
    public Task estimate(
            @PathVariable String id,
            @RequestBody EstimateRequest request
            ) {
        Task task = taskService.getAll()
                .stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow();

        task.setEstimateDays(request.getEstimateDays());
        return taskService.create(task);
    }

    @PostMapping("/{id}/calculate-end-date")
    public Task calculateEndDate(
            @PathVariable String id,
            @RequestBody CalculateRequest request
    ) {
        Task task = taskService.getAll()
                .stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (task.getEstimateDays() == null) {
            throw new IllegalStateException(
                    "Task has no estimate. Engineer must submit estimate first."
            );
        }

        var settings = settingsService.get();
        if (settings == null) {
            throw new IllegalStateException("Work settings not configured");
        }

        task.setStartDateTime(request.getStartDateTime());
        task.setEndDateTime(
                timeCalculationService.calculateEndDate(
                        request.getStartDateTime(),
                        task.getEstimateDays(),
                        settings
                )
        );

        return taskService.create(task);
    }

}