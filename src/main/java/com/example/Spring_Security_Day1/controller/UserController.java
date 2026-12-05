package com.example.Spring_Security_Day1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    // Secured endpoint: only a logged-in user can see this
    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }
}
