package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PsychologicalDimensionServiceTest {

    PsychologicalDimensionService service = new PsychologicalDimensionService();

    @Test
    void getDimensionType_returnsPsychological() {
        assertThat(service.getDimensionType()).isEqualTo(DimensionType.PSYCHOLOGICAL);
    }

    @Test
    void computeScore_returnsValueBetween0And1() {
        double score = service.computeScore(1L, 2L);
        assertThat(score).isBetween(0.0, 1.0);
    }

    @Test
    void computeScore_isDeterministic() {
        assertThat(service.computeScore(1L, 2L)).isEqualTo(service.computeScore(1L, 2L));
    }
}
