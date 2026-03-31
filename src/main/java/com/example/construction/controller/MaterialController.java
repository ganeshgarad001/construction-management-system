package com.example.construction.controller;

import com.example.construction.model.Material;
import com.example.construction.model.Project;
import com.example.construction.repository.MaterialRepository;
import com.example.construction.repository.ProjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/materials")
@CrossOrigin(origins = "*")
public class MaterialController {

    private final MaterialRepository materialRepository;
    private final ProjectRepository projectRepository;

    public MaterialController(MaterialRepository materialRepository, ProjectRepository projectRepository) {
        this.materialRepository = materialRepository;
        this.projectRepository = projectRepository;
    }

    @PostMapping
    public ResponseEntity<?> createMaterial(@RequestBody Material material, @RequestParam Long projectId) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Project not found"));
        }
        material.setProject(project);
        return ResponseEntity.ok(materialRepository.save(material));
    }

    @GetMapping
    public ResponseEntity<List<Material>> getAllMaterials() {
        return ResponseEntity.ok(materialRepository.findAll());
    }
}
