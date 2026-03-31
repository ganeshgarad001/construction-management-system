package com.example.construction.controller;

import com.example.construction.model.DailyProgress;
import com.example.construction.model.Project;
import com.example.construction.model.User;
import com.example.construction.repository.DailyProgressRepository;
import com.example.construction.repository.ProjectRepository;
import com.example.construction.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "*")
public class DailyProgressController {

    private final DailyProgressRepository dailyProgressRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public DailyProgressController(DailyProgressRepository dailyProgressRepository,
                                   ProjectRepository projectRepository,
                                   UserRepository userRepository) {
        this.dailyProgressRepository = dailyProgressRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> addProgress(@RequestBody DailyProgress progress,
                                         @RequestParam Long projectId,
                                         @RequestParam Long userId) {
        Project project = projectRepository.findById(projectId).orElse(null);
        User user = userRepository.findById(userId).orElse(null);

        if (project == null || user == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Project or user not found"));
        }

        progress.setProject(project);
        progress.setUpdatedBy(user);

        if (progress.getUpdateDate() == null) {
            progress.setUpdateDate(LocalDate.now());
        }

        return ResponseEntity.ok(dailyProgressRepository.save(progress));
    }

    @GetMapping
    public ResponseEntity<List<DailyProgress>> getProgress() {
        return ResponseEntity.ok(dailyProgressRepository.findAll());
    }
}
