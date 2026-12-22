package com.velazduran.labodegapi.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velazduran.labodegapi.entities.Auth;
import com.velazduran.labodegapi.entities.User;
import com.velazduran.labodegapi.repositories.AuthRepository;
import com.velazduran.labodegapi.repositories.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class AppUsersController {

    private final UserRepository userRepository;
    private final AuthRepository authRepository;

    public AppUsersController(UserRepository userRepository, AuthRepository authRepository) {
        this.userRepository = userRepository;
        this.authRepository = authRepository;
    }

    @PostMapping("/users")
    public String createUser() {
        User user = new User();

        Auth auth = new Auth();
        auth.setUsername("newuser" + ThreadLocalRandom.current().nextInt(1, 1001));
        auth.setKeyHash("hashedpassword");

        user.setAuth(auth);

        userRepository.save(user);

        String userConcatenatedValues = 
        "User ID: " + user.getId()
        + ", Last login: " + user.getLastLogin()
        + ", Auth ID: " + user.getAuth().getId()
        + ", Username: " + user.getAuth().getUsername()
        + ", Key hash: " + user.getAuth().getKeyHash()
        ;

        return userConcatenatedValues;
    }

    @GetMapping("/users")
    public List<String> getAllUsers() {

        List<User> users = userRepository.findAll();
        List<String> userConcatenatedValues = new ArrayList<>();
        for (User user : users) {
            String concatenatedValue = 
                "User ID: " + user.getId()
                + ", Last login: " + user.getLastLogin()
                // + ", Auth ID: " + user.getAuth().getId()
                // + ", Username: " + user.getAuth().getUsername()
                // + ", Key hash: " + user.getAuth().getKeyHash()
                ; 
                //makes n+1 even with lazy loading
                //remove lazy loading from parent and make a custom fetch method to join user and auth to avoid n+1 problem
            userConcatenatedValues.add(concatenatedValue);
        }
        return userConcatenatedValues;
    }

    @GetMapping("/auths")
    public List<String> getAllAuths() {

        List<Auth> auths = authRepository.findAll();
        List<String> authConcatenatedValues = new ArrayList<>();
        for (Auth auth : auths) {
            String concatenatedValue = 
                "Auth ID: " + auth.getId()
                + ", Username: " + auth.getUsername()
                + ", Key hash: " + auth.getKeyHash();
            authConcatenatedValues.add(concatenatedValue);
        }
        return authConcatenatedValues;
    }
}
