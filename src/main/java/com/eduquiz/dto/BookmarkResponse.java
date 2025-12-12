package com.eduquiz.dto;

import java.time.LocalDateTime;

public class BookmarkResponse {
    private Long id;
    private Long userId;
    private Long quizId;
    private String quizTitle;
    private LocalDateTime createdAt;

    public BookmarkResponse() {}

    public BookmarkResponse(Long id, Long userId, Long quizId, String quizTitle, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.quizId = quizId;
        this.quizTitle = quizTitle;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getQuizId() { return quizId; }
    public void setQuizId(Long quizId) { this.quizId = quizId; }

    public String getQuizTitle() { return quizTitle; }
    public void setQuizTitle(String quizTitle) { this.quizTitle = quizTitle; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}