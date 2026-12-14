package com.velazduran.labodegapi.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppUsersController {

    @GetMapping("/users")
    public String[] getAllUsers() {
        return new String[]{
            "User 1",
            "User 2",
            "User 3"
        };
    }
}
