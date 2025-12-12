package com.eduquiz.dto;

public class AnswerDto {
    private Long questionId;
    private String answer; // expected "A","B","C","D"

    public AnswerDto() {}

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }
}