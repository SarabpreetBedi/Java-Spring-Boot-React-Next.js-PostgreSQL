package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.springframework.stereotype.Service;

@Service
public class AstrologyDimensionService implements DimensionScoreProvider {

    @Override
    public DimensionType getDimensionType() {
        return DimensionType.ASTROLOGY;
    }

    @Override
    public double computeScore(Long userAId, Long userBId) {
        return 0.4 + (Math.abs((userAId * 7 + userBId) % 7) * 0.085);
    }
}
