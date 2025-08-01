package com.example.fitness.dto;

import lombok.Data;

@Data
public class CreateExerciseDTO {
    private String name;
    private int sets;
    private int reps;
    private int restTime;
}
