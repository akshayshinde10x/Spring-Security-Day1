package com.example.Spring_Security_Day1.dto;

import lombok.Data;

// No "role" field: users cannot choose their own role (every new user is a USER)
@Data
public class RegisterDTO {
    private String name;
    private String email;
    private String password;
}
