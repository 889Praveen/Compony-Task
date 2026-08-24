package com.efive.formmaster.formmaster.dto;

import lombok.Data;

@Data
public class MasterUserDto {

	private int id;
	private String images;
	private String first_name;
	private String last_name;
	private String email;
	private String password;
	private String contact_no;
	private String gender;
	private String valid_from;
	private String valid_to;
	private int active;
	private int role_id;
	private int created_by;
	private int updated_by;

}