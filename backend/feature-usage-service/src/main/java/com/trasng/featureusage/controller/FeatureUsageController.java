package com.trasng.featureusage.controller;
import com.trasng.featureusage.entity.FeatureUsage;
import com.trasng.featureusage.service.FeatureUsageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/usage")
@Tag(name = "Feature Usage", description = "Feature usage endpoints")
public class FeatureUsageController {
    @Autowired
    private FeatureUsageService service;
    @GetMapping("/top")
    @Operation(summary = "Get top features")
    public ResponseEntity<List<FeatureUsage>> getTop() {
        return ResponseEntity.ok(service.getTopFeatures());
    }
    @GetMapping("/summary")
    @Operation(summary = "Get usage summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        return ResponseEntity.ok(service.getSummary());
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed usage data")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<FeatureUsage> usage) {
        service.seedUsage(usage);
        return ResponseEntity.ok(Map.of("message", "Usage data seeded"));
    }
}




