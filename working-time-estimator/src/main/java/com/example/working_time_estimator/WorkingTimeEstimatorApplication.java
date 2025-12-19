package com.example.working_time_estimator;

import com.example.working_time_estimator.model.Role;
import com.example.working_time_estimator.model.User;
import com.example.working_time_estimator.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WorkingTimeEstimatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkingTimeEstimatorApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {
            if (repo.findByUsername("pm").isEmpty()) {
                repo.save(new User(null, "pm", "{noop}pm123", Role.PM));
            }
        };
    }
}
