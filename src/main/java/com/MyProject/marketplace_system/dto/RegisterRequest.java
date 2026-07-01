package com.MyProject.marketplace_system.dto;

//package com.example.marketplace.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String email;
    private String password;
}
