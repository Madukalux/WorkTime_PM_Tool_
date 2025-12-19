package com.example.working_time_estimator.service;


import com.example.working_time_estimator.model.Task;

import java.util.List;

public interface TaskService {
    Task create(Task task);
    List<Task> getAll();
}
