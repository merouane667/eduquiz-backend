package com.eduquiz.dto;

import com.eduquiz.model.Difficulty;

public class QuizRequest {
    private String title;
    private Long categoryId;
    private Difficulty difficulty;

    public QuizRequest() {}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }
}