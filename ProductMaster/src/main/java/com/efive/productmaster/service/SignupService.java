package com.efive.productmaster.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efive.productmaster.dto.UserRequestDto;
import com.efive.productmaster.entity.Users;
import com.efive.productmaster.repository.UserRepository;

@Service
public class SignupService{

	@Autowired
    UserRepository userRepository;

	 public String curddata(UserRequestDto dto) {
		 
		   if (dto.getUsername() == null || dto.getUsername().trim().isEmpty()) {
		        return "Username required";
		    }

		   

		    if (dto.getUsername().length() < 3 || dto.getUsername().length() > 20) {
		        return "Username must be between 3 and 20 characters";
		    }

		    
		    if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
		        return "Email required";
		    }

		    if (!dto.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
		        return "Invalid Email format";
		    }

		    if(userRepository.existsByEmail(dto.getEmail()))
		    {
		    	return "Email already exists  ";
		    }
		    
		    if (dto.getPassword() == null || dto.getPassword().isEmpty()) {
		        return "Password required";
		    }

		    if (dto.getPassword() == null || dto.getPassword().trim().isEmpty()) {
		        return "Password required *";
		    }

		    
		    String password = dto.getPassword().trim();

		  
		    if (password.length() < 8) {
		        return "Password must be at least 8 characters";
		    }

		   
		    if (password.length() > 20) {
		        return "Password must not exceed 20 characters";
		    }

		
		    if (!password.matches(".*[A-Z].*")) {
		        return "At least one uppercase letter required";
		    }

		   
		    if (!password.matches(".*[a-z].*")) {
		        return "At least one lowercase letter required";
		    }

		    if (!password.matches(".*[0-9].*")) {
		        return "At least one number required";
		    }

		    if (!password.matches(".*[@#$%^&+=!].*")) {
		        return "At least one special character required (@#$%^&+=!)";
		    }

		
		    if (password.contains(" ")) {
		        return "Password must not contain spaces";
		    }
		    
		    
		    String pattern = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!])[A-Za-z\\d@#$%^&+=!]{8,20}$";

		    if (dto.getPassword() == null || !dto.getPassword().matches(pattern)) {
		        return "Password must be 8-20 chars with uppercase, lowercase, number & special character";
		    }
			
		    
		 
        Users user = new Users();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
         
         userRepository.save(user);
         
         return"SUCCESS";
    }

}