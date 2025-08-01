package com.example.fitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fitness.model.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
