package com.eduquiz.service;

import com.eduquiz.dto.BookmarkRequest;
import com.eduquiz.dto.BookmarkResponse;
import com.eduquiz.model.Bookmark;
import com.eduquiz.model.Quiz;
import com.eduquiz.repository.BookmarkRepository;
import com.eduquiz.repository.QuizRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final QuizRepository quizRepository;

    public BookmarkService(BookmarkRepository bookmarkRepository, QuizRepository quizRepository) {
        this.bookmarkRepository = bookmarkRepository;
        this.quizRepository = quizRepository;
    }

    @Transactional
    public BookmarkResponse addBookmark(Long quizId, BookmarkRequest req) {
        Long userId = req.getUserId();
        Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new IllegalArgumentException("Quiz not found"));

        // idempotent: return existing if present
        return bookmarkRepository.findByUserIdAndQuizId(userId, quizId)
                .map(b -> toDto(b))
                .orElseGet(() -> {
                    Bookmark b = new Bookmark(userId, quiz);
                    Bookmark saved = bookmarkRepository.save(b);
                    return toDto(saved);
                });
    }

    @Transactional
    public void removeBookmark(Long quizId, BookmarkRequest req) {
        Long userId = req.getUserId();
        bookmarkRepository.deleteByUserIdAndQuizId(userId, quizId);
    }

    @Transactional(readOnly = true)
    public Page<BookmarkResponse> listBookmarks(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Bookmark> p = bookmarkRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable);
        return new PageImpl<>(
                p.getContent().stream().map(this::toDto).collect(Collectors.toList()),
                pageable,
                p.getTotalElements()
        );
    }

    @Transactional(readOnly = true)
    public boolean isBookmarked(Long userId, Long quizId) {
        return bookmarkRepository.existsByUserIdAndQuizId(userId, quizId);
    }

    private BookmarkResponse toDto(Bookmark b) {
        return new BookmarkResponse(
                b.getId(),
                b.getUserId(),
                b.getQuiz().getId(),
                b.getQuiz().getTitle(),
                b.getCreatedAt()
        );
    }
}