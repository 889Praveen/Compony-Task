package com.efive.formmaster.formmaster.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.ProfileRepository;

@Service
public class ProfileService{
	
	@Autowired
	private ProfileRepository ProfileService;
	
	
	
	private int getLoggedInUserId() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Users user = ProfileService.findUserByUsername(email);
		return user != null ? user.getId() : 0;
	}
	
	public List<Map<String, Object>> getAllProfileData()
	{
		return ProfileService.profile(getLoggedInUserId());
	}
	
}