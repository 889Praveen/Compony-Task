package com.efive.formmaster.formmaster.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.formmaster.formmaster.dto.FormResponseDto;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.Fill_FormRepository;
import com.efive.formmaster.formmaster.service.Fill_FormService;

@RestController
@RequestMapping("/api")
public class Fill_FormRestController{
	
	@Autowired
	private Fill_FormService service;
	@Autowired
	private Fill_FormRepository repo;
	
	private int getLoggedInUserId() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Users user = repo.findUserByUsername(email);
		return user != null ? user.getId() : 0;
	}
	
	@PostMapping("/CreateFormData")
	public List<Map<String, Object>> loadData()
	{
	  return service.getLoadDataService();
	}
	
	@GetMapping("/fill-form/{formId}")
	public List<Map<String, Object>> PreviewQuestion(
	        @PathVariable("formId") Integer formId) {
	    return service.getQuestions(formId);
	}
	
	@PostMapping("/AnswarsSave")
	public ResponseEntity<String> submitForm(@RequestBody FormResponseDto dto) {
	    dto.setUserid(getLoggedInUserId());
	    String result = service.saveForm(dto);
	    return ResponseEntity.ok(result);
	}
	
	
	@GetMapping("/checkSubmitForm/{formId}")
	public ResponseEntity<?> checkSubmitForm(@PathVariable("formId") Integer formId) {
	    boolean alreadySubmitted =service.isAlreadySubmitted(formId, getLoggedInUserId());
	    if (alreadySubmitted) {
	        return ResponseEntity.badRequest() .body("You have already submitted this form.");
	    }
	    return ResponseEntity.ok(true);
	}
	
	
}




