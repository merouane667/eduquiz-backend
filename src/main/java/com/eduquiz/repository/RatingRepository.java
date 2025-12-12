package com.eduquiz.repository;

import com.eduquiz.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByQuizIdAndUserId(Long quizId, Long userId);
    List<Rating> findByQuizId(Long quizId);
    Long countByQuizId(Long quizId);
}