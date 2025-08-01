package com.example.fitness.dto;

import java.util.List;

import lombok.Data;

@Data
public class CreateWorkoutPlanDTO {
    private String title;
    private String description;
    private Long trainerId;
    private List<CreateExerciseDTO> exercises;
}
