package com.example.construction.controller;

import com.example.construction.dto.LoginRequest;
import com.example.construction.dto.LoginResponse;
import com.example.construction.model.User;
import com.example.construction.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        return userRepository.findByUsernameAndPassword(loginRequest.getUsername(), loginRequest.getPassword())
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok(
                        new LoginResponse(user.getId(), user.getUsername(), user.getRole(), "Login successful")
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Invalid username or password")));
    }

    @GetMapping("/workers")
    public ResponseEntity<?> getWorkersAndEngineers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
}
