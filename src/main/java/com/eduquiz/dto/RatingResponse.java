package com.eduquiz.dto;

import java.time.LocalDateTime;

public class RatingResponse {
    private Long id;
    private Long userId;
    private Integer value;
    private LocalDateTime createdAt;

    public RatingResponse() {}

    public RatingResponse(Long id, Long userId, Integer value, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.value = value;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Integer getValue() { return value; }
    public void setValue(Integer value) { this.value = value; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}