package com.efive.productmaster.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efive.productmaster.dto.UserRequestDto;
import com.efive.productmaster.entity.Users;
import com.efive.productmaster.repository.UserRepository;

@Service
public class LoginService {
	@Autowired
	UserRepository userrepository;

	public String loginuserlogic(UserRequestDto dto) {
		// Optional<Users> user=userrepository.findByUsername(dto.getUsername());
		Optional<Users> emailuser = userrepository.findByEmail(dto.getEmail());

		if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
			return "Email is required *";
		}

		if (dto.getPassword() == null || dto.getPassword().trim().isEmpty()) {
			return "Password is required *";
		}

		if (emailuser.isEmpty()) {
			return "Invalid Email.Please Enter Valid Email *";
		}

		if (!emailuser.get().getPassword().equals(dto.getPassword())) {
			return "Invalid Password. Please Enter Valid Password *";
		}

		return "login";
	}
	
	


	 

}