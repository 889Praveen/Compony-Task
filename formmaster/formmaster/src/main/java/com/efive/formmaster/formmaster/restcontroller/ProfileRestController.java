package com.efive.formmaster.formmaster.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.formmaster.formmaster.service.ProfileService;

@RestController
@RequestMapping("/api")
public class ProfileRestController{
	
	@Autowired
	private ProfileService service;
	
	
	@GetMapping("/getprofile")
	public List<Map<String, Object>> ProfilleData()
	{
		List<Map<String, Object>> result = service.getAllProfileData();
		
		for(Map<String,Object> m:result)
		{
			System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::"+m);
		}
		
	
		return result;
	}
	
}