package com.trasng.support.controller;
import com.trasng.support.entity.Ticket;
import com.trasng.support.service.SupportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/support")
@Tag(name = "Support", description = "Support ticket endpoints")
public class SupportController {
    @Autowired
    private SupportService supportService;
    @GetMapping("/tickets")
    @Operation(summary = "Get tickets")
    public ResponseEntity<List<Ticket>> getTickets(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(supportService.getTickets(status));
    }
    @PostMapping("/tickets")
    @Operation(summary = "Create ticket")
    public ResponseEntity<Ticket> createTicket(@RequestBody Ticket ticket) {
        return ResponseEntity.ok(supportService.createTicket(ticket));
    }
    @PostMapping("/seed")
    @Operation(summary = "Seed tickets")
    public ResponseEntity<Map<String, String>> seed(@RequestBody List<Ticket> tickets) {
        supportService.seedTickets(tickets);
        return ResponseEntity.ok(Map.of("message", "Tickets seeded"));
    }
}




