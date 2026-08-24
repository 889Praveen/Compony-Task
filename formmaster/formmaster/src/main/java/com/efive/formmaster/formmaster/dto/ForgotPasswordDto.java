package com.efive.formmaster.formmaster.dto;

import lombok.Data;

@Data
public class ForgotPasswordDto{

	private String email;
	private String newPassword;
	private String confirmPassword;
}