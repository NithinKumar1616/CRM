package com.trasng.engineering.controller;
import com.trasng.engineering.entity.PullRequest;
import com.trasng.engineering.service.EngineeringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/engineering")
@Tag(name = "Engineering", description = "Engineering endpoints")
public class EngineeringController {
    @Autowired
    private EngineeringService engineeringService;
    @GetMapping("/pr-metrics")
    @Operation(summary = "Get PR metrics")
    public ResponseEntity<Map<String, Object>> getPRMetrics() {
        return ResponseEntity.ok(engineeringService.getPRMetrics());
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed PRs")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<PullRequest> prs) {
        engineeringService.seedPRs(prs);
        return ResponseEntity.ok(Map.of("message", "PRs seeded"));
    }
}




