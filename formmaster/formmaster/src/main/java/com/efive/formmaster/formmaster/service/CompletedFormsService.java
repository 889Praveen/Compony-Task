package com.efive.formmaster.formmaster.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.*;
import com.efive.formmaster.formmaster.service.CompletedFormsService;

@Service
public class CompletedFormsService {

    @Autowired
    private Completed_FormsRepository completedFormsRepository;
    @Autowired
    private IndexRepository IR;
    
    private int getLoggedInUserId() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Users user = IR.findUserByUsername(email);
		return user != null ? user.getId() : 0;
	}
    public List<Map<String, Object>> getCompletedForms() {
    	System.out.println("::::::::::::::::::::::::::WWWWWWWWWW::::::WWWWWW:W::W:"+getLoggedInUserId());
        return completedFormsRepository.getCompletedForms(getLoggedInUserId());
    }
    
    public List<Map<String,Object>> getPreview(Integer responseId){
        return completedFormsRepository.getPreview(responseId);
    }
    
    public List<Map<String, Object>> getPreviewData(Integer responseId) {
        return completedFormsRepository.getPreviewByResponseId(responseId);
    }
    
}