package com.example.matchmaking.compatibility.dimension;

import com.example.matchmaking.compatibility.domain.DimensionType;

/**
 * Pluggable dimension score provider. Each dimension (psychological, values, etc.)
 * implements this interface.
 */
public interface DimensionScoreProvider {

    DimensionType getDimensionType();

    /**
     * Computes compatibility score between two users for this dimension.
     * @return score in [0.0, 1.0]
     */
    double computeScore(Long userAId, Long userBId);
}
