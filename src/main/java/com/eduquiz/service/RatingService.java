package com.eduquiz.service;

import com.eduquiz.dto.RatingRequest;
import com.eduquiz.dto.RatingResponse;
import com.eduquiz.dto.RatingSummaryResponse;
import com.eduquiz.model.Quiz;
import com.eduquiz.model.Rating;
import com.eduquiz.repository.RatingRepository;
import com.eduquiz.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.OptionalDouble;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final QuizRepository quizRepository;

    public RatingService(RatingRepository ratingRepository, QuizRepository quizRepository) {
        this.ratingRepository = ratingRepository;
        this.quizRepository = quizRepository;
    }

    @Transactional
    public RatingResponse submitOrUpdate(Long quizId, RatingRequest req) {
        if (req.getValue() == null || req.getValue() < 1 || req.getValue() > 5) {
            throw new IllegalArgumentException("Rating value must be between 1 and 5");
        }

        Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new IllegalArgumentException("Quiz not found"));

        return ratingRepository.findByQuizIdAndUserId(quizId, req.getUserId())
                .map(existing -> {
                    existing.setValue(req.getValue());
                    Rating updated = ratingRepository.save(existing);
                    return new RatingResponse(updated.getId(), updated.getUserId(), updated.getValue(), updated.getCreatedAt());
                })
                .orElseGet(() -> {
                    Rating r = new Rating(req.getUserId(), req.getValue());
                    r.setQuiz(quiz);
                    Rating saved = ratingRepository.save(r);
                    quiz.getRatings().add(saved);
                    return new RatingResponse(saved.getId(), saved.getUserId(), saved.getValue(), saved.getCreatedAt());
                });
    }

    @Transactional(readOnly = true)
    public RatingSummaryResponse getSummary(Long quizId) {
        var ratings = ratingRepository.findByQuizId(quizId);
        if (ratings == null || ratings.isEmpty()) return new RatingSummaryResponse(null, 0L);
        OptionalDouble avg = ratings.stream().mapToInt(Rating::getValue).average();
        return new RatingSummaryResponse(avg.isPresent() ? avg.getAsDouble() : null, (long) ratings.size());
    }

    @Transactional(readOnly = true)
    public RatingResponse getUserRating(Long quizId, Long userId) {
        return ratingRepository.findByQuizIdAndUserId(quizId, userId)
                .map(r -> new RatingResponse(r.getId(), r.getUserId(), r.getValue(), r.getCreatedAt()))
                .orElse(null);
    }
}