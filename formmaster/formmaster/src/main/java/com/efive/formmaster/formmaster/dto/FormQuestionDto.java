package com.efive.formmaster.formmaster.dto;

import java.util.List;

import lombok.Data;

@Data
public class FormQuestionDto {

	private int formid;
	private int id;
	private String questionlabel;
	private String questionname;
	private String description;
	private Integer answertypeid;
	private Integer required_answer;
	private List<OptionDto> options;

	private Integer validation_answer;
	private String validation_type;
}