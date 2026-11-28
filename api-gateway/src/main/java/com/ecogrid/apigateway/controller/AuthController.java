package com.ecogrid.apigateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JdbcTemplate jdbcTemplate;

    public AuthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        try {
            String username = request.get("username");
            String email = request.get("email");
            String password = request.get("password");
            String fullName = request.getOrDefault("fullName", "EcoGrid User");
            String phone = request.getOrDefault("phone", "0000000000");
            String gridZone = request.getOrDefault("gridZone", "ZONE-A");

            Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE username = ? OR email = ?", Integer.class, username, email);
            
            if (count != null && count > 0) {
                return ResponseEntity.badRequest().body(Map.of("error", "Username or email already exists"));
            }

            jdbcTemplate.update(
                "INSERT INTO users (username, email, password, full_name, phone, grid_zone, enabled) VALUES (?, ?, ?, ?, ?, ?, true)",
                username, email, password, fullName, phone, gridZone
            );

            Long userId = jdbcTemplate.queryForObject(
                "SELECT id FROM users WHERE username = ?", Long.class, username);

            jdbcTemplate.update(
                "INSERT INTO user_roles (user_id, role_id) VALUES (?, 2)", userId
            );

            return ResponseEntity.ok(Map.of("message", "User registered successfully!"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("error", "Database error: " + e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        List<Map<String, Object>> users = jdbcTemplate.queryForList(
            "SELECT id, username, email, full_name, grid_zone FROM users WHERE username = ? AND password = ?", username, password
        );

        if (users.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials or user not found."));
        }

        Map<String, Object> user = users.get(0);
        String token = "eyJhbGciOiJIUzI1NiJ9.user_" + user.get("id") + "_token";

        return ResponseEntity.ok(Map.of(
            "token", token,
            "user", user
        ));
    }
}