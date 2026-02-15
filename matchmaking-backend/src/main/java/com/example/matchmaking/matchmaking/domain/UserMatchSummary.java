package com.example.matchmaking.matchmaking.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Read model: only fields needed for match list.
 * Avoids loading full user + profile + all compatibility rows.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserMatchSummary {

    private Long id;
    private String displayName;
    private String photoUrl;
    private double compatibilityScore;
}
