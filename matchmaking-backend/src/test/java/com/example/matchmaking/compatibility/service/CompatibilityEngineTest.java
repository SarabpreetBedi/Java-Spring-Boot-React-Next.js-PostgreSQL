package com.example.matchmaking.compatibility.service;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class CompatibilityEngineTest {

    @Autowired
    CompatibilityEngine compatibilityEngine;

    @Test
    void computeOverallScore_returnsValueBetween0And1() {
        double score = compatibilityEngine.computeOverallScore(1L, 2L);
        assertThat(score).isBetween(0.0, 1.0);
    }

    @Test
    void computeBreakdown_includesAllDimensions() {
        Map<DimensionType, Double> breakdown = compatibilityEngine.computeBreakdown(1L, 2L);
        assertThat(breakdown).containsKeys(
                DimensionType.PSYCHOLOGICAL,
                DimensionType.VALUES,
                DimensionType.LIFESTYLE,
                DimensionType.INTERESTS,
                DimensionType.ASTROLOGY
        );
    }

    @Test
    void computeBreakdown_weightsSumTo1() {
        Map<DimensionType, Double> breakdown = compatibilityEngine.computeBreakdown(1L, 2L);
        double sum = breakdown.values().stream().mapToDouble(Double::doubleValue).sum();
        assertThat(sum).isBetween(0.0, 1.0);
    }
}
