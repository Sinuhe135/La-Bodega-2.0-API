package com.velazduran.labodegapi.controllers;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.velazduran.labodegapi.entities.Auth;
import com.velazduran.labodegapi.entities.User;
import com.velazduran.labodegapi.repositories.AuthRepository;
import com.velazduran.labodegapi.repositories.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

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
            String concatenatedValue = getUserConcatenatedValues(user);
            userConcatenatedValues.add(concatenatedValue);
        }
        return userConcatenatedValues;
    }

    @PutMapping("/users/{id}")
    @Transactional
    public String updateUser(@PathVariable UUID id)
    {
        User user = userRepository.findById(id).orElse(null);
        if(user == null)
        {
            return "User not found";
        }

        user.setLastLogin(Instant.now());

        String userConcatenatedValues = getUserConcatenatedValues(user);
        return userConcatenatedValues;
    }

    @DeleteMapping("/users/{id}")
    @Transactional
    public String deleteUser(@PathVariable UUID id)
    {
        User user = userRepository.findById(id).orElse(null);
        if(user == null)
        {
            return "User not found";
        }

        userRepository.delete(user);

        return "Deleted "+ user.getId();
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

    private String getUserConcatenatedValues(User user) {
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
        return concatenatedValue;
    }
}
