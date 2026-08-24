package com.efive.formmaster.formmaster.dto;

public class FormAnswerDto {

    private Integer questionid;
    private String answer;

    public Integer getQuestionid() {
        return questionid;
    }

    public void setQuestionid(Integer questionid) {
        this.questionid = questionid;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}