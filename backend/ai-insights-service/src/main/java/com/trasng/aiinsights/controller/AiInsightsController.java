package com.trasng.aiinsights.controller;
import com.trasng.aiinsights.dto.InsightsResponse;
import com.trasng.aiinsights.service.AiInsightsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/ai/insights")
@Tag(name = "AI Insights", description = "AI insights endpoints")
public class AiInsightsController {
    @Autowired
    private AiInsightsService aiInsightsService;
    @GetMapping("/{module}")
    @Operation(summary = "Get AI insights for module")
    public ResponseEntity<InsightsResponse> getInsights(@PathVariable String module) {
        return ResponseEntity.ok(aiInsightsService.getInsights(module));
    }
}




