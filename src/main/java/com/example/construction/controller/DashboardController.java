package com.example.construction.controller;

import com.example.construction.model.TaskStatus;
import com.example.construction.repository.ExpenseRepository;
import com.example.construction.repository.ProjectRepository;
import com.example.construction.repository.TaskRepository;
import com.example.construction.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final ExpenseRepository expenseRepository;
    private final NotificationService notificationService;

    public DashboardController(ProjectRepository projectRepository,
                               TaskRepository taskRepository,
                               ExpenseRepository expenseRepository,
                               NotificationService notificationService) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.expenseRepository = expenseRepository;
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getDashboardSummary() {
        long totalProjects = projectRepository.count();
        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.countByStatus(TaskStatus.COMPLETED);
        long pendingTasks = totalTasks - completedTasks;
        BigDecimal totalExpenses = expenseRepository.getTotalExpenses();

        return ResponseEntity.ok(Map.of(
                "totalProjects", totalProjects,
                "totalTasks", totalTasks,
                "completedTasks", completedTasks,
                "pendingTasks", pendingTasks,
                "totalExpenses", totalExpenses,
                "deadlineAlerts", notificationService.getUpcomingDeadlineTasks()
        ));
    }
}
