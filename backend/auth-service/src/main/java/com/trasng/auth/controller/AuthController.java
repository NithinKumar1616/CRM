package com.trasng.auth.controller;

import com.trasng.auth.dto.LoginRequest;
import com.trasng.auth.dto.RegisterRequest;
import com.trasng.auth.dto.AuthResponse;
import com.trasng.auth.entity.User;
import com.trasng.auth.repository.UserRepository;
import com.trasng.auth.service.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Authentication endpoints")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    @Operation(summary = "Login user")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    @Operation(summary = "Register new user")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setRole(request.getRole() != null ? request.getRole() : "USER");
        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/seed")
    @Operation(summary = "Seed admin user")
    public ResponseEntity<Map<String, String>> seed() {
        if (userRepository.findByEmail("admin@trasng.local").isEmpty()) {
            User admin = new User();
            admin.setEmail("admin@trasng.local");
            admin.setPassword(passwordEncoder.encode("Trasng123!"));
            admin.setName("Admin User");
            admin.setRole("ADMIN");
            userRepository.save(admin);
        }
        Map<String, String> response = new HashMap<>();
        response.put("message", "Admin user seeded");
        return ResponseEntity.ok(response);
    }
}




