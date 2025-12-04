package com.trasng.feedback.controller;
import com.trasng.feedback.entity.Feedback;
import com.trasng.feedback.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/feedback")
@Tag(name = "Feedback", description = "Customer feedback endpoints")
public class FeedbackController {
    @Autowired
    private FeedbackService service;
    @GetMapping
    @Operation(summary = "Get all feedback")
    public ResponseEntity<List<Feedback>> getAll() {
        return ResponseEntity.ok(service.getAllFeedback());
    }
    @PostMapping
    @Operation(summary = "Create feedback")
    public ResponseEntity<Feedback> create(@RequestBody Feedback feedback) {
        return ResponseEntity.ok(service.createFeedback(feedback));
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed feedback")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<Feedback> feedback) {
        service.seedFeedback(feedback);
        return ResponseEntity.ok(Map.of("message", "Feedback seeded"));
    }
}




