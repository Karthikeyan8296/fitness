package com.example.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TrainerLoginResponse {
    private String message;
    private Long trainerId;
}
