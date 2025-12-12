package com.eduquiz.controller;

import com.eduquiz.dto.PlayQuizRequest;
import com.eduquiz.dto.PlayQuizResponse;
import com.eduquiz.model.UserScore;
import com.eduquiz.service.ScoreService;
import com.eduquiz.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
public class ScoreController {

    private final ScoreService scoreService;
    private final UserRepository userRepository;

    public ScoreController(ScoreService scoreService, UserRepository userRepository) {
        this.scoreService = scoreService;
        this.userRepository = userRepository;
    }

    // Play a quiz - authenticated users only
    @PostMapping("/api/quizzes/{quizId}/play")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PlayQuizResponse> playQuiz(@PathVariable Long quizId, @RequestBody PlayQuizRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String usernameOrEmail = auth == null ? null : auth.getName();
        PlayQuizResponse resp = scoreService.playQuiz(quizId, request, usernameOrEmail);
        return ResponseEntity.ok(resp);
    }

    // Get current user scores (owner or admin)
    @GetMapping("/api/users/{userId}/scores")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<UserScore>> getUserScores(@PathVariable Long userId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String name = auth == null ? null : auth.getName();
        // allow admin or owner
        boolean isAdmin = auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        Long currentUserId = null;
        if (name != null) {
            currentUserId = userRepository.findByEmail(name).map(u -> u.getId()).orElse(null);
        }
        if (!isAdmin && (currentUserId == null || !currentUserId.equals(userId))) {
            return ResponseEntity.status(403).build();
        }
        List<UserScore> scores = scoreService.getUserScores(userId);
        return ResponseEntity.ok(scores);
    }

    // Leaderboard for a quiz (public)
    @GetMapping("/api/quizzes/{quizId}/top-scores")
    public ResponseEntity<List<UserScore>> topScores(@PathVariable Long quizId, @RequestParam(defaultValue = "10") int limit) {
        List<UserScore> list = scoreService.getTopScoresForQuiz(quizId, limit);
        return ResponseEntity.ok(list);
    }
}