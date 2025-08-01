package com.example.fitness.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.fitness.dto.CreateWorkoutPlanDTO;
import com.example.fitness.model.WorkoutPlan;
import com.example.fitness.services.WorkoutPlanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class WorkoutPlanController {
    private final WorkoutPlanService workoutPlanService;

    @PostMapping("/create")
    public ResponseEntity<String> createPlan(@RequestBody CreateWorkoutPlanDTO dto) {
        return ResponseEntity.ok(workoutPlanService.createWorkoutPlan(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutPlan> getPlan(@PathVariable Long id) {
        return ResponseEntity.ok(workoutPlanService.getPlan(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updatePlan(@PathVariable Long id, @RequestBody CreateWorkoutPlanDTO dto) {
        return ResponseEntity.ok(workoutPlanService.updatePlan(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlan(@PathVariable Long id, @RequestParam Long trainerId) {
        return ResponseEntity.ok(workoutPlanService.deletePlan(id, trainerId));
    }

    @GetMapping("/all")
    public ResponseEntity<List<WorkoutPlan>> getAllPlans() {
        return ResponseEntity.ok(workoutPlanService.getAllPlans());
    }
}
