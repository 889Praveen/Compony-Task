package com.efive.formmaster.formmaster.dto;

import java.util.List;

public class FormResponseDto {

    private Integer formid;
    private Integer userid;
    private List<FormAnswerDto> answers;

    public Integer getFormid() {
        return formid;
    }

    public void setFormid(Integer formid) {
        this.formid = formid;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public List<FormAnswerDto> getAnswers() {
        return answers;
    }

    public void setAnswers(List<FormAnswerDto> answers) {
        this.answers = answers;
    }
}