package com.efive.productmaster.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.efive.productmaster.service.SignupService;

@Controller
public class HomeController {
	
	@Autowired
	SignupService ser;
	
	@GetMapping("/index")
	public String home()
	{
		return "index";
	}
	
	@GetMapping("/signup")
	public String signup() 
	{	
	   return "signup";
	}
		
	@GetMapping("/categorymaster")
	public String categorymaster()
	{
		return "category_master";
	}
	
	@GetMapping("/subcategorymaster")
	public String subCategoryMaster() {
		return "sub_category_master";
	}
	
	@GetMapping("/productmaster")
	public String productMaster() {
		return "product_master";
	}
	
	
	
	

   
	
	
	
}
