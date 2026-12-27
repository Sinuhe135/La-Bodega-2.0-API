package com.velazduran.labodegapi.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.transaction.annotation.Transactional;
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
    @Transactional
    public String createUser() {
        User user = new User();
        userRepository.save(user);

        Auth auth = new Auth();
        auth.setUsername("newuser" + ThreadLocalRandom.current().nextInt(1, 1001));
        auth.setKeyHash("hashedpassword");

        user.setAuth(auth);

        if (true)
        {
            throw new RuntimeException("Simulated exception to test transaction rollback");
        }
        
        authRepository.save(auth);

        String userConcatenatedValues = 
        "User ID: " + user.getId()
        + ", Last login: " + user.getLastLogin()
        + ", Auth ID from user: " + user.getAuth().getId()
        + ", Auth ID: " + auth.getId()
        + ", Username: " + auth.getUsername()
        + ", Key hash: " + auth.getKeyHash()
        ;

        return userConcatenatedValues;
    }

    @GetMapping("/users")
    public List<String> getAllUsers() {

        List<User> users = userRepository.findAllWithAuth();
        List<String> userConcatenatedValues = new ArrayList<>();
        for (User user : users) {
            String concatenatedValue = 
                "User ID: " + user.getId()
                + ", Last login: " + user.getLastLogin();

            if(user.getAuth() != null){
                concatenatedValue += 
                    ", Auth ID from user: " + user.getAuth().getId()
                    + ", Username: " + user.getAuth().getUsername()
                    + ", Key hash: " + user.getAuth().getKeyHash();
            }
            else{
                concatenatedValue += ", Auth: null";
            }
            userConcatenatedValues.add(concatenatedValue);
        }
        return userConcatenatedValues;
    }

    // make put users that updates the last login

    // make delete users that deletes the user and the auth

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
