package com.example.matchmaking.matchmaking.service;

import com.example.matchmaking.compatibility.service.CompatibilityEngine;
import com.example.matchmaking.matchmaking.domain.UserMatchSummary;
import com.example.matchmaking.user.domain.User;
import com.example.matchmaking.user.repository.UserRepository;
import com.example.matchmaking.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final CompatibilityEngine compatibilityEngine;

    @Value("${matchmaking.compatibility.top-matches-limit:50}")
    private int topMatchesLimit;

    public List<UserMatchSummary> getMatches(Long userId, int limit, double minScore) {
        userService.getById(userId); // ensure user exists

        return StreamSupport.stream(userRepository.findAll().spliterator(), false)
                .filter(u -> !u.getId().equals(userId))
                .map(u -> toSummary(u, userId))
                .filter(s -> s.getCompatibilityScore() >= minScore)
                .sorted((a, b) -> Double.compare(b.getCompatibilityScore(), a.getCompatibilityScore()))
                .limit(Math.min(limit, topMatchesLimit))
                .collect(Collectors.toList());
    }

    private UserMatchSummary toSummary(User user, Long requestingUserId) {
        double score = compatibilityEngine.computeOverallScore(requestingUserId, user.getId());
        return UserMatchSummary.builder()
                .id(user.getId())
                .displayName(user.getDisplayName())
                .photoUrl(user.getPhotoUrl())
                .compatibilityScore(score)
                .build();
    }
}
