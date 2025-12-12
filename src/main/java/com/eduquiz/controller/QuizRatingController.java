package com.eduquiz.controller;

import com.eduquiz.dto.RatingRequest;
import com.eduquiz.dto.RatingResponse;
import com.eduquiz.dto.RatingSummaryResponse;
import com.eduquiz.service.RatingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes/{quizId}/rating")
public class QuizRatingController {

    private final RatingService ratingService;

    public QuizRatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @GetMapping
    public ResponseEntity<RatingSummaryResponse> summary(@PathVariable Long quizId) {
        return ResponseEntity.ok(ratingService.getSummary(quizId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<RatingResponse> userRating(@PathVariable Long quizId, @PathVariable Long userId) {
        RatingResponse r = ratingService.getUserRating(quizId, userId);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }

    @PostMapping
    public ResponseEntity<RatingResponse> submit(@PathVariable Long quizId, @RequestBody RatingRequest req) {
        RatingResponse created = ratingService.submitOrUpdate(quizId, req);
        return ResponseEntity.ok(created);
    }
}