package com.example.matchmaking.matchmaking.api;

import com.example.matchmaking.matchmaking.domain.UserMatchSummary;
import com.example.matchmaking.matchmaking.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @GetMapping
    public ResponseEntity<List<UserMatchSummary>> getMatches(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "20") int limit,
            @RequestParam(defaultValue = "0.0") double minScore) {
        List<UserMatchSummary> matches = matchService.getMatches(userId, limit, minScore);
        return ResponseEntity.ok(matches);
    }
}
