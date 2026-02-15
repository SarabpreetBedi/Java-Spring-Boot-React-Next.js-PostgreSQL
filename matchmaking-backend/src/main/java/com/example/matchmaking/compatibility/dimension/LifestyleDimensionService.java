package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.springframework.stereotype.Service;

@Service
public class LifestyleDimensionService implements DimensionScoreProvider {

    @Override
    public DimensionType getDimensionType() {
        return DimensionType.LIFESTYLE;
    }

    @Override
    public double computeScore(Long userAId, Long userBId) {
        return 0.55 + (Math.abs((userAId + userBId * 2) % 5) * 0.09);
    }
}
