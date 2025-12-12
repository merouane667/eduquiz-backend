package com.eduquiz.repository;

import com.eduquiz.model.Difficulty;
import com.eduquiz.model.Quiz;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCategoryId(Long categoryId);
    List<Quiz> findByDifficulty(Difficulty difficulty);

    // fetch quiz with questions and category to avoid lazy init issues when serializing
    @EntityGraph(attributePaths = {"questions", "category"})
    Optional<Quiz> findById(Long id);
}