package com.efive.formmaster.formmaster.dto;


import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
@Data
public class FormMasterDto
{
	    private int id;
	    private String form_no;
	    private String title_text_english;
	    private String alias_name;
	    private Integer active;
	    private Integer module_id;
	    private Integer characteristic_id;
	    private Integer sub_characteristic_id;
	    private String recurrence;
	    private String start_month;
	    private String compliance_period;
	    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	    private Date effective_date;
	    private String text_english;
        private Integer required_answer;
	    private int update_by;
	    private int created_by;
	    private List<FormQuestionDto> questions;

	
	
	/*
	 * private int id; private String form_no; private String title_text_english;
	 * private String alias_name; private int module_id; private int
	 * characteristic_id; private int sub_characteristic_id; private String
	 * recurrence; private String start_month; private String compliance_period;
	 * 
	 * @JsonFormat(pattern = "dd/MM/yyyy") private Date effective_date; private
	 * String text_english; private int active; private int create_by; private int
	 * update_by; private List<FormQuestionDto> questions;
	 */
}