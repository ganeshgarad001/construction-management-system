package com.example.construction.controller;

import com.example.construction.model.Project;
import com.example.construction.model.Task;
import com.example.construction.model.TaskStatus;
import com.example.construction.model.User;
import com.example.construction.repository.ProjectRepository;
import com.example.construction.repository.TaskRepository;
import com.example.construction.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskController(TaskRepository taskRepository, ProjectRepository projectRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task,
                                        @RequestParam Long projectId,
                                        @RequestParam(required = false) Long userId) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Project not found"));
        }
        task.setProject(project);

        if (userId != null) {
            User user = userRepository.findById(userId).orElse(null);
            if (user == null) {
                return ResponseEntity.badRequest().body(Map.of("message", "User not found"));
            }
            task.setAssignedTo(user);
        }

        if (task.getStatus() == null) {
            task.setStatus(TaskStatus.PENDING);
        }

        return ResponseEntity.ok(taskRepository.save(task));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskRepository.findAll());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateTaskStatus(@PathVariable Long id, @RequestParam TaskStatus status) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Task not found"));
        }
        task.setStatus(status);
        return ResponseEntity.ok(taskRepository.save(task));
    }
}
