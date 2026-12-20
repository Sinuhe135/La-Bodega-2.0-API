package com.velazduran.labodegapi.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velazduran.labodegapi.entities.User;
import com.velazduran.labodegapi.repositories.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class AppUsersController {

    private final UserRepository userRepository;

    public AppUsersController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/users")
    public User createUser() {
        User user = new User();
        return userRepository.save(user);
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
