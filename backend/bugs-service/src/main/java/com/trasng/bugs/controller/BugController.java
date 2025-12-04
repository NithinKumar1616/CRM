package com.trasng.bugs.controller;
import com.trasng.bugs.entity.Bug;
import com.trasng.bugs.service.BugService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/bugs")
@Tag(name = "Bugs", description = "Bug tracking endpoints")
public class BugController {
    @Autowired
    private BugService service;
    @GetMapping
    @Operation(summary = "Get all bugs")
    public ResponseEntity<List<Bug>> getAll() {
        return ResponseEntity.ok(service.getAllBugs());
    }
    @PostMapping
    @Operation(summary = "Create bug")
    public ResponseEntity<Bug> create(@RequestBody Bug bug) {
        return ResponseEntity.ok(service.createBug(bug));
    }
    @PatchMapping("/{id}")
    @Operation(summary = "Update bug")
    public ResponseEntity<Bug> update(@PathVariable Long id, @RequestBody Bug bug) {
        return ResponseEntity.ok(service.updateBug(id, bug));
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed bugs")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<Bug> bugs) {
        service.seedBugs(bugs);
        return ResponseEntity.ok(Map.of("message", "Bugs seeded"));
    }
}




