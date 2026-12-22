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
        userRepository.save(user);

        Auth auth = new Auth();
        auth.setUsername("newuser" + ThreadLocalRandom.current().nextInt(1, 1001));
        auth.setKeyHash("hashedpassword");
        auth.setUser(user);
        
        authRepository.save(auth);
        //make transaction
        //study entity states

        String userConcatenatedValues = 
        "User ID: " + user.getId()
        + ", Last login: " + user.getLastLogin()
        + ", Auth ID: " + auth.getId()
        + ", Username: " + auth.getUsername()
        + ", Key hash: " + auth.getKeyHash()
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
                //make custom fetch to get every auth for each user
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
