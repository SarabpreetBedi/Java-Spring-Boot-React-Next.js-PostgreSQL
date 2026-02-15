package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.springframework.stereotype.Service;

@Service
public class InterestsDimensionService implements DimensionScoreProvider {

    @Override
    public DimensionType getDimensionType() {
        return DimensionType.INTERESTS;
    }

    @Override
    public double computeScore(Long userAId, Long userBId) {
        return 0.5 + (Math.abs((userAId - userBId + 10) % 6) * 0.08);
    }
}
