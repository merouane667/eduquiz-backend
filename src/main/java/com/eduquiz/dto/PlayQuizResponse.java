package com.eduquiz.dto;

import java.util.List;

public class PlayQuizResponse {
    private Long quizId;
    private Long userId;
    private int score;
    private int maxScore;
    private double percentage;
    private List<PlayQuizDetail> details;

    public PlayQuizResponse() {}

    public Long getQuizId() { return quizId; }
    public void setQuizId(Long quizId) { this.quizId = quizId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getMaxScore() { return maxScore; }
    public void setMaxScore(int maxScore) { this.maxScore = maxScore; }

    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }

    public List<PlayQuizDetail> getDetails() { return details; }
    public void setDetails(List<PlayQuizDetail> details) { this.details = details; }
}