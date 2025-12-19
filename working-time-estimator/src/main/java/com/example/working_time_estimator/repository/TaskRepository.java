package com.example.working_time_estimator.repository;

import com.example.working_time_estimator.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByEngineerId(String engineerId);
}
