package com.example.fitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fitness.model.WorkoutPlan;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {

}
