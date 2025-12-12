package com.eduquiz.repository;

import com.eduquiz.model.Bookmark;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    boolean existsByUserIdAndQuizId(Long userId, Long quizId);
    Optional<Bookmark> findByUserIdAndQuizId(Long userId, Long quizId);
    void deleteByUserIdAndQuizId(Long userId, Long quizId);
    Page<Bookmark> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
}