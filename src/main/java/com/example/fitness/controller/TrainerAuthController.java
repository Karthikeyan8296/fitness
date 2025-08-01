package com.example.fitness.controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fitness.dto.TrainerLoginRequest;
import com.example.fitness.dto.TrainerLoginResponse;
import com.example.fitness.model.Trainer;
import com.example.fitness.repository.TrainerRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/trainers")
@RequiredArgsConstructor
public class TrainerAuthController {
    private final TrainerRepository trainerRepo;

    @PostMapping("/login")
    public ResponseEntity<TrainerLoginResponse> login(@RequestBody TrainerLoginRequest req) {
        Optional<Trainer> trainerOpt = trainerRepo.findByEmail(req.getEmail());

        if (trainerOpt.isPresent() && trainerOpt.get().getPassword().equals(req.getPassword())) {
            Trainer trainer = trainerOpt.get();
            if (!trainer.isCertified()) {
                return ResponseEntity.status(403).body(new TrainerLoginResponse("Not certified", null));
            }
            return ResponseEntity.ok(new TrainerLoginResponse("Login successful", trainer.getId()));
        }

        return ResponseEntity.status(401).body(new TrainerLoginResponse("Invalid credentials", null));
    }
}
