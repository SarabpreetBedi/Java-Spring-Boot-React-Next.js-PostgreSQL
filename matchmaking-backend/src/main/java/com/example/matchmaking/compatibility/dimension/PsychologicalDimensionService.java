package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.springframework.stereotype.Service;

/**
 * Placeholder: in production, would call test/profile data.
 */
@Service
public class PsychologicalDimensionService implements DimensionScoreProvider {

    @Override
    public DimensionType getDimensionType() {
        return DimensionType.PSYCHOLOGICAL;
    }

    @Override
    public double computeScore(Long userAId, Long userBId) {
        // Stub: would fetch MBTI, Big Five, etc. and compute similarity
        return 0.5 + (Math.abs((userAId + userBId) % 5) * 0.1);
    }
}
