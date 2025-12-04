package com.trasng.featurerequests.controller;
import com.trasng.featurerequests.entity.FeatureRequest;
import com.trasng.featurerequests.service.FeatureRequestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/requests")
@Tag(name = "Feature Requests", description = "Feature request endpoints")
public class FeatureRequestController {
    @Autowired
    private FeatureRequestService service;
    @GetMapping
    @Operation(summary = "Get all requests")
    public ResponseEntity<List<FeatureRequest>> getAll() {
        return ResponseEntity.ok(service.getAllRequests());
    }
    @PostMapping
    @Operation(summary = "Create request")
    public ResponseEntity<FeatureRequest> create(@RequestBody FeatureRequest request) {
        return ResponseEntity.ok(service.createRequest(request));
    }
    @PostMapping("/{id}/vote")
    @Operation(summary = "Vote for request")
    public ResponseEntity<FeatureRequest> vote(@PathVariable Long id) {
        return ResponseEntity.ok(service.vote(id));
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed requests")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<FeatureRequest> requests) {
        service.seedRequests(requests);
        return ResponseEntity.ok(Map.of("message", "Requests seeded"));
    }
}




