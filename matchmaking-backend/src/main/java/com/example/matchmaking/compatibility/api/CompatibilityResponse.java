package com.example.matchmaking.compatibility.api;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class CompatibilityResponse {
    private Long userAId;
    private Long userBId;
    private double overallScore;
    private Map<String, Double> breakdown;
}
