package com.example.working_time_estimator.service.Impl;

import com.example.working_time_estimator.model.User;
import com.example.working_time_estimator.repository.UserRepository;
import com.example.working_time_estimator.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(User user) {
        return userRepository.save(user);
    }
}
