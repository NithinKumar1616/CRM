package com.trasng.sales.controller;
import com.trasng.sales.entity.Deal;
import com.trasng.sales.service.SalesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/sales")
@Tag(name = "Sales", description = "Sales endpoints")
public class SalesController {
    @Autowired
    private SalesService salesService;
    @GetMapping("/deals")
    @Operation(summary = "Get all deals")
    public ResponseEntity<List<Deal>> getDeals() {
        return ResponseEntity.ok(salesService.getAllDeals());
    }
    @GetMapping("/pipeline")
    @Operation(summary = "Get sales pipeline")
    public ResponseEntity<List<Deal>> getPipeline() {
        return ResponseEntity.ok(salesService.getPipeline());
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed sales data")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<Map<String, Object>> deals) {
        List<Deal> dealList = deals.stream().map(m -> {
            Deal d = new Deal();
            d.setCustomerName((String) m.get("customerName"));
            d.setAmount(new BigDecimal(m.get("amount").toString()));
            d.setStatus((String) m.get("status"));
            return d;
        }).toList();
        salesService.seedDeals(dealList);
        return ResponseEntity.ok(Map.of("message", "Sales data seeded"));
    }
}




