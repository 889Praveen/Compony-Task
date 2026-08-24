package com.efive.productmaster.dto;

import lombok.Data;

@Data
public class UserRequestDto
{
	private String username;
    private String email;
    private String password;
    private String cpassword;
    
}