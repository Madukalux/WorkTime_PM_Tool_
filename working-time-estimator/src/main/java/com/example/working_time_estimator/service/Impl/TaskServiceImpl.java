package com.example.working_time_estimator.service.Impl;

import com.example.working_time_estimator.model.Task;
import com.example.working_time_estimator.repository.TaskRepository;
import com.example.working_time_estimator.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task create(Task task) {
        return repository.save(task);
    }

    @Override
    public List<Task> getAll() {
        return repository.findAll();
    }
}
