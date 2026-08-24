package com.efive.formmaster.formmaster.controller;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {

	@GetMapping("/")
	public String home() {
		return "index";
	}
	@GetMapping("/master_users")
	public String masterusers() {
	    return "master_users";
	}
	
	@GetMapping("/master_form")
	public String masterform() {
	    return "master_form";
	}
	
	@GetMapping("/fill_forms")
	public String fillforms() {
	    return "fill_forms";
	}
	@GetMapping("/completed_forms")
	public String complete_foems() {
		return "completed_forms";
	}
	@GetMapping("/profile")
	public String header() {
	    return "profile";
	}
	
}