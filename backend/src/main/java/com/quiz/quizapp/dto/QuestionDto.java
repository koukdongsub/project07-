package com.quiz.quizapp.dto;

public class QuestionDto {
    private Long id;
    private String questionText;
    private String hint;
    private int orderNum;

    public QuestionDto() {}

    public QuestionDto(Long id, String questionText, String hint, int orderNum) {
        this.id = id;
        this.questionText = questionText;
        this.hint = hint;
        this.orderNum = orderNum;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public String getHint() { return hint; }
    public void setHint(String hint) { this.hint = hint; }
    public int getOrderNum() { return orderNum; }
    public void setOrderNum(int orderNum) { this.orderNum = orderNum; }
}
