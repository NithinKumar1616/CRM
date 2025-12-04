package com.trasng.hypercare.controller;
import com.trasng.hypercare.entity.Session;
import com.trasng.hypercare.service.HypercareService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/hypercare")
@Tag(name = "Hypercare", description = "Hypercare endpoints")
public class HypercareController {
    @Autowired
    private HypercareService hypercareService;
    @GetMapping("/sessions")
    @Operation(summary = "Get all sessions")
    public ResponseEntity<List<Session>> getSessions() {
        return ResponseEntity.ok(hypercareService.getAllSessions());
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed sessions")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<Session> sessions) {
        hypercareService.seedSessions(sessions);
        return ResponseEntity.ok(Map.of("message", "Sessions seeded"));
    }
}




