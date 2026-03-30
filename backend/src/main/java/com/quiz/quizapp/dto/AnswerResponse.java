package com.quiz.quizapp.dto;

public class AnswerResponse {
    private boolean correct;
    private String correctAnswer;
    private String message;

    public AnswerResponse() {}

    public AnswerResponse(boolean correct, String correctAnswer, String message) {
        this.correct = correct;
        this.correctAnswer = correctAnswer;
        this.message = message;
    }

    public boolean isCorrect() { return correct; }
    public void setCorrect(boolean correct) { this.correct = correct; }
    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
