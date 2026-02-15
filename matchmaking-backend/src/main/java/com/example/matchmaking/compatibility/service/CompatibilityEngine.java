package com.example.matchmaking.compatibility.service;

import com.example.matchmaking.compatibility.dimension.DimensionScoreProvider;
import com.example.matchmaking.compatibility.domain.DimensionType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Orchestrator: calls dimension providers, applies weights, aggregates.
 */
@Service
@RequiredArgsConstructor
public class CompatibilityEngine {

    private final List<DimensionScoreProvider> dimensionProviders;

    @Value("${matchmaking.compatibility.weights.psychological:0.25}")
    private double weightPsychological;

    @Value("${matchmaking.compatibility.weights.values:0.25}")
    private double weightValues;

    @Value("${matchmaking.compatibility.weights.lifestyle:0.20}")
    private double weightLifestyle;

    @Value("${matchmaking.compatibility.weights.interests:0.20}")
    private double weightInterests;

    @Value("${matchmaking.compatibility.weights.astrology:0.10}")
    private double weightAstrology;

    public double computeOverallScore(Long userAId, Long userBId) {
        Map<DimensionType, Double> breakdown = computeBreakdown(userAId, userBId);
        return breakdown.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }

    public Map<DimensionType, Double> computeBreakdown(Long userAId, Long userBId) {
        Map<DimensionType, Double> scores = new EnumMap<>(DimensionType.class);
        Map<DimensionType, Double> weights = getWeights();

        for (DimensionScoreProvider provider : dimensionProviders) {
            DimensionType dim = provider.getDimensionType();
            double score = provider.computeScore(userAId, userBId);
            double weight = weights.getOrDefault(dim, 0.0);
            scores.put(dim, score * weight);
        }
        return scores;
    }

    private Map<DimensionType, Double> getWeights() {
        return Map.of(
                DimensionType.PSYCHOLOGICAL, weightPsychological,
                DimensionType.VALUES, weightValues,
                DimensionType.LIFESTYLE, weightLifestyle,
                DimensionType.INTERESTS, weightInterests,
                DimensionType.ASTROLOGY, weightAstrology
        );
    }
}
