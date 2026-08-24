package com.efive.formmaster.formmaster.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.formmaster.formmaster.service.CompletedFormsService;

@RestController
@RequestMapping("/api")
public class CompletedFormsController {

   @Autowired
   private CompletedFormsService completedFormsService;

    @PostMapping("/completedForms")
    public List<Map<String, Object>> getCompletedForms() {
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::API Called");
    	List<Map<String, Object>> response = completedFormsService.getCompletedForms();
        return response;
        
    }

    @GetMapping("/preview/{responseId}")
    public List<Map<String, Object>> getPreview(@PathVariable("responseId") Integer responseId) {
        return completedFormsService.getPreviewData(responseId);
    }
    
}