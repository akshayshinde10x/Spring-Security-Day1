package com.example.Spring_Security_Day1.controller;

import com.example.Spring_Security_Day1.dto.RegisterDTO;
import com.example.Spring_Security_Day1.entity.Users;
import com.example.Spring_Security_Day1.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor // constructor injection: Lombok generates a constructor for the final field
public class AuthController {

    private final AuthService authService;

    // Saves a new user in the database. Login itself is Spring Security's default form at /login.
    @PostMapping("/register")
    public Users register(@RequestBody RegisterDTO register) {
        return authService.register(register);
    }
}
