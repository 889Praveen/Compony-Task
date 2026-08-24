package com.efive.formmaster.formmaster.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class ProfileDto{
	
	private String first_name;
	private String last_name;
	private Date valid_to;
	private Date valid_from;
	private int gender;
	private String images;
	private String role;
}