package com.quiz.quizapp.dto;

public class AnswerRequest {
    private Long questionId;
    private String userAnswer;

    public AnswerRequest() {}

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public String getUserAnswer() { return userAnswer; }
    public void setUserAnswer(String userAnswer) { this.userAnswer = userAnswer; }
}
