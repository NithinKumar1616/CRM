package com.trasng.implementation.controller;
import com.trasng.implementation.entity.Project;
import com.trasng.implementation.service.ImplementationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/implementation")
@Tag(name = "Implementation", description = "Implementation endpoints")
public class ImplementationController {
    @Autowired
    private ImplementationService implementationService;
    @GetMapping("/projects")
    @Operation(summary = "Get all projects")
    public ResponseEntity<List<Project>> getProjects() {
        return ResponseEntity.ok(implementationService.getAllProjects());
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed projects")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<Project> projects) {
        implementationService.seedProjects(projects);
        return ResponseEntity.ok(Map.of("message", "Projects seeded"));
    }
}




