package com.efive.formmaster.formmaster.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.formmaster.formmaster.dto.ForgotPasswordDto;
import com.efive.formmaster.formmaster.service.ForgotPasswordService;


@RestController
@RequestMapping("/api")
public class ForgotPasswordController {

    @Autowired
    private ForgotPasswordService service;

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ForgotPasswordDto dto) {

        String result = service.resetPassword(dto);
System.out.println(":::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::"+result);
        if (result.equals("Password reset successfully.")) {
            return ResponseEntity.ok(result);
        }

        return ResponseEntity.badRequest().body(result);
    }
}