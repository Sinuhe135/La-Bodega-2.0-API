package com.velazduran.labodegapi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velazduran.labodegapi.entities.Message;

@RestController 
public class MessageController {

    @RequestMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot!";
    }

    @RequestMapping("/message")
    public Message sayMessage() {
        Message msg = new Message();
        msg.text = "This is a simple message from Spring Boot!";
        return msg;
    }
}
