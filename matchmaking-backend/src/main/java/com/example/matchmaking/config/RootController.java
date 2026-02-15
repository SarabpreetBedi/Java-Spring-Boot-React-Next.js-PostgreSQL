package com.example.matchmaking.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        return ResponseEntity.ok(Map.of(
                "service", "matchmaking-backend",
                "status", "up",
                "api", "/api/users, /api/matches, /api/compatibility"
        ));
    }
}
