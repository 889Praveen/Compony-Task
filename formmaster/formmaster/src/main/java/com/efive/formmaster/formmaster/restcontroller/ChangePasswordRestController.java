package com.efive.formmaster.formmaster.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.formmaster.formmaster.dto.ChangePasswordDTO;
import com.efive.formmaster.formmaster.service.ChangePasswordService;

@RestController
@RequestMapping("/api")
public class ChangePasswordRestController{
	
	@Autowired
	private ChangePasswordService service;
	
	@PostMapping("/changePassword")
	public ResponseEntity<String> changePassword(@RequestBody ChangePasswordDTO dto) {
	    String msg = service.changePasswordService(dto);
	    if(msg.equals("success"))
	    {
	    return ResponseEntity.ok("Your password has been changed successfully.");
	    }
	    else
	    {
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg);
	    }
	   
	}
}