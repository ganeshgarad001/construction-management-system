package com.example.construction.controller;

import com.example.construction.model.Expense;
import com.example.construction.model.Project;
import com.example.construction.repository.ExpenseRepository;
import com.example.construction.repository.ProjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseRepository expenseRepository;
    private final ProjectRepository projectRepository;

    public ExpenseController(ExpenseRepository expenseRepository, ProjectRepository projectRepository) {
        this.expenseRepository = expenseRepository;
        this.projectRepository = projectRepository;
    }

    @PostMapping
    public ResponseEntity<?> createExpense(@RequestBody Expense expense, @RequestParam Long projectId) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Project not found"));
        }
        expense.setProject(project);
        return ResponseEntity.ok(expenseRepository.save(expense));
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.ok(expenseRepository.findAll());
    }
}
