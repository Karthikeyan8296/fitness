package com.example.fitness.dto;

import lombok.Data;

@Data
public class TrainerLoginRequest {
    private String email;
    private String password;
}

