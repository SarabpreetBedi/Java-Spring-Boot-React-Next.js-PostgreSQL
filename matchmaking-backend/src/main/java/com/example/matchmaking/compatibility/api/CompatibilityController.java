package com.example.matchmaking.compatibility.api;

import com.example.matchmaking.compatibility.domain.DimensionType;
import com.example.matchmaking.compatibility.service.CompatibilityEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/compatibility")
@RequiredArgsConstructor
public class CompatibilityController {

    private final CompatibilityEngine compatibilityEngine;

    @GetMapping
    public ResponseEntity<CompatibilityResponse> getCompatibility(
            @RequestParam Long userA,
            @RequestParam Long userB,
            @RequestParam(defaultValue = "false") boolean includeBreakdown) {

        double overall = compatibilityEngine.computeOverallScore(userA, userB);

        CompatibilityResponse response = CompatibilityResponse.builder()
                .userAId(userA)
                .userBId(userB)
                .overallScore(overall)
                .build();

        if (includeBreakdown) {
            Map<DimensionType, Double> breakdown = compatibilityEngine.computeBreakdown(userA, userB);
            response.setBreakdown(breakdown.entrySet().stream()
                    .collect(Collectors.toMap(e -> e.getKey().name(), Map.Entry::getValue)));
        }

        return ResponseEntity.ok(response);
    }
}
