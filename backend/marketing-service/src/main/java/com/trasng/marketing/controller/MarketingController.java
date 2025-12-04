package com.trasng.marketing.controller;
import com.trasng.marketing.entity.ABTest;
import com.trasng.marketing.entity.Campaign;
import com.trasng.marketing.service.MarketingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/marketing")
@Tag(name = "Marketing", description = "Marketing endpoints")
public class MarketingController {
    @Autowired
    private MarketingService marketingService;
    @GetMapping("/campaigns")
    @Operation(summary = "Get all campaigns")
    public ResponseEntity<List<Campaign>> getCampaigns() {
        return ResponseEntity.ok(marketingService.getAllCampaigns());
    }
    @GetMapping("/ab-tests")
    @Operation(summary = "Get all AB tests")
    public ResponseEntity<List<ABTest>> getABTests() {
        return ResponseEntity.ok(marketingService.getAllABTests());
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed marketing data")
    public ResponseEntity<Map<String, String>> seed(@RequestBody Map<String, Object> data) {
        @SuppressWarnings("unchecked")
        List<Campaign> campaigns = ((List<Map<String, Object>>) data.get("campaigns")).stream()
                .map(m -> {
                    Campaign c = new Campaign();
                    c.setName((String) m.get("name"));
                    c.setStatus((String) m.get("status"));
                    c.setConversions(((Number) m.get("conversions")).intValue());
                    return c;
                }).toList();
        @SuppressWarnings("unchecked")
        List<ABTest> abTests = ((List<Map<String, Object>>) data.get("abTests")).stream()
                .map(m -> {
                    ABTest t = new ABTest();
                    t.setName((String) m.get("name"));
                    t.setVariantAConversions(((Number) m.get("variantAConversions")).intValue());
                    t.setVariantBConversions(((Number) m.get("variantBConversions")).intValue());
                    return t;
                }).toList();
        marketingService.seedData(campaigns, abTests);
        return ResponseEntity.ok(Map.of("message", "Marketing data seeded"));
    }
}




