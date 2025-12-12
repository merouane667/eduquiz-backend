package com.eduquiz.dto;

import java.util.List;

public class PlayQuizRequest {
    private List<AnswerDto> answers;

    public PlayQuizRequest() {}

    public List<AnswerDto> getAnswers() { return answers; }
    public void setAnswers(List<AnswerDto> answers) { this.answers = answers; }
}