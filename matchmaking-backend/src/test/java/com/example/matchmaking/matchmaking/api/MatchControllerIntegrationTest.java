package com.example.matchmaking.matchmaking.api;

import com.example.matchmaking.AbstractIntegrationTest;
import com.example.matchmaking.user.domain.User;
import com.example.matchmaking.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class MatchControllerIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void getMatches_returnsMatchesForUser() throws Exception {
        User u1 = userRepository.save(User.builder().email("a@b.com").displayName("Alice").build());
        User u2 = userRepository.save(User.builder().email("b@b.com").displayName("Bob").build());
        User u3 = userRepository.save(User.builder().email("c@b.com").displayName("Charlie").build());

        mockMvc.perform(get("/api/matches")
                        .param("userId", u1.getId().toString())
                        .param("limit", "10")
                        .param("minScore", "0.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].displayName", containsInAnyOrder("Bob", "Charlie")))
                .andExpect(jsonPath("$[*].compatibilityScore", everyItem(greaterThanOrEqualTo(0.0))));
    }

    @Test
    void getMatches_excludesRequestingUser() throws Exception {
        User u1 = userRepository.save(User.builder().email("a@b.com").displayName("Alice").build());

        mockMvc.perform(get("/api/matches")
                        .param("userId", u1.getId().toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }
}
