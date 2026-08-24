package com.efive.productmaster.restcontroller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.productmaster.dto.UserRequestDto;
import com.efive.productmaster.entity.Users;
import com.efive.productmaster.repository.UserRepository;
import com.efive.productmaster.service.CategoryMasterService;
import com.efive.productmaster.service.LoginService;
import com.efive.productmaster.service.SignupService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api")
public class UsersRestController {

	@Autowired
	SignupService signupService;
	@Autowired
	LoginService loginservice;
	@Autowired
	CategoryMasterService categorymasterservice;
	@Autowired
	UserRepository userrepository;

	@PostMapping("/savedata")
	public ResponseEntity<String> registerUser(@RequestBody UserRequestDto dto) {

		try {

			String signupMessage = signupService.curddata(dto);

			if (signupMessage.equalsIgnoreCase("SUCCESS")) {
				return ResponseEntity.status(HttpStatus.CREATED).body(signupMessage);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(signupMessage);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
	}

	@PostMapping("/loginuser")
	public ResponseEntity<String> loginuser(@RequestBody UserRequestDto dto, HttpSession session) {
		try {
			String loginMessage = loginservice.loginuserlogic(dto);

			if (loginMessage.equalsIgnoreCase("login")) {
				session.setAttribute("email", dto.getEmail());
				return ResponseEntity.status(HttpStatus.CREATED).body(loginMessage);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(loginMessage);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
		}
	}
	
	
	@PostMapping("/loginusername")
	public ResponseEntity<String> getUsername(HttpSession session) {
	    try {
	        String email = (String) session.getAttribute("email");

	        if (email != null) {
	            Optional<Users> user = userrepository.findByEmail(email);

	            if (user.isPresent()) {
	                return ResponseEntity.ok(user.get().getUsername());
	            }
	        }

	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    }
	}
}
