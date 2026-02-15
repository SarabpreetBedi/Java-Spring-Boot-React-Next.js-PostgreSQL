package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;
import org.springframework.stereotype.Service;

@Service
public class ValuesDimensionService implements DimensionScoreProvider {

    @Override
    public DimensionType getDimensionType() {
        return DimensionType.VALUES;
    }

    @Override
    public double computeScore(Long userAId, Long userBId) {
        return 0.6 + (Math.abs((userAId * 3 + userBId) % 4) * 0.1);
    }
}
