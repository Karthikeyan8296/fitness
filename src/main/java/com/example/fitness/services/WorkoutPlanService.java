package com.example.fitness.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.fitness.dto.CreateWorkoutPlanDTO;
import com.example.fitness.model.Exercise;
import com.example.fitness.model.Trainer;
import com.example.fitness.model.WorkoutPlan;
import com.example.fitness.repository.ExerciseRepository;
import com.example.fitness.repository.TrainerRepository;
import com.example.fitness.repository.WorkoutPlanRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkoutPlanService {
    private final WorkoutPlanRepository workoutPlanRepo;
    private final TrainerRepository trainerRepo;
    private final ExerciseRepository exerciseRepo;

    public WorkoutPlan getPlan(Long id) {
        return workoutPlanRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout plan not found"));
    }

    public String createWorkoutPlan(CreateWorkoutPlanDTO dto) {
        Trainer trainer = trainerRepo.findById(dto.getTrainerId())
                .orElseThrow(() -> new RuntimeException("Trainer not found"));

        if (!trainer.isCertified()) {
            throw new RuntimeException("Only certified trainers can create workout plans");
        }

        WorkoutPlan plan = WorkoutPlan.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .trainer(trainer)
                .build();

        final WorkoutPlan savedPlan = workoutPlanRepo.save(plan);

        List<Exercise> exercises = dto.getExercises().stream()
                .map(e -> Exercise.builder()
                        .name(e.getName())
                        .sets(e.getSets())
                        .reps(e.getReps())
                        .restTime(e.getRestTime())
                        .workoutPlan(savedPlan)
                        .build())
                .collect(Collectors.toList());

        exerciseRepo.saveAll(exercises);

        return "Workout Plan Created Successfully";
    }

    public String updatePlan(Long planId, CreateWorkoutPlanDTO dto) {
        WorkoutPlan existing = workoutPlanRepo.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        if (!existing.getTrainer().getId().equals(dto.getTrainerId())) {
            throw new RuntimeException("Unauthorized: Only creator can update the plan");
        }

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.getExercises().clear(); // or handle update logic per exercise

        List<Exercise> updatedExercises = dto.getExercises().stream()
                .map(e -> Exercise.builder()
                        .name(e.getName())
                        .sets(e.getSets())
                        .reps(e.getReps())
                        .restTime(e.getRestTime())
                        .workoutPlan(existing)
                        .build())
                .toList();

        exerciseRepo.saveAll(updatedExercises);
        workoutPlanRepo.save(existing);

        return "Workout plan updated";
    }

    public String deletePlan(Long planId, Long trainerId) {
        WorkoutPlan plan = workoutPlanRepo.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        if (!plan.getTrainer().getId().equals(trainerId)) {
            throw new RuntimeException("Unauthorized: Cannot delete others' plans");
        }

        workoutPlanRepo.delete(plan);
        return "Plan deleted";
    }

    public List<WorkoutPlan> getAllPlans() {
        return workoutPlanRepo.findAll();
    }

}
