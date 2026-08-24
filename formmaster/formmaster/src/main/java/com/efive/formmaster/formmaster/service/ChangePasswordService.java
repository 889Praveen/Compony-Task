package com.efive.formmaster.formmaster.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.dto.ChangePasswordDTO;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.ChangePasswordRepository;
import com.efive.formmaster.formmaster.repository.IndexRepository;

@Service
public class ChangePasswordService {

	@Autowired
	private JavaMailSender mailSender;
    @Autowired
    private IndexRepository repo;
    @Autowired
    private ChangePasswordRepository changepassword;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private int getLoggedInUserId() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = repo.findUserByUsername(email);
        return user != null ? user.getId() : 0;
    }

    public String changePasswordService(ChangePasswordDTO dto) {

        dto.setUserId(getLoggedInUserId());

        String currentHashedPassword = changepassword.findCurrentPassword(dto.getUserId());

        if (currentHashedPassword == null) {
            return "User not found.";
        }

    
        if (!passwordEncoder.matches(dto.getCurrentPassword(), currentHashedPassword)) {
            return "Current password is incorrect.";
        }

        if (dto.getCurrentPassword() == null || dto.getCurrentPassword().length() < 8) {
            return "Current password must be at least 8 characters long.";
        }
        
        
        if (dto.getCurrentPassword().equals(dto.getNewPassword())) {
            return "Please enter a new password that is different from your current password.";
        }


        String newHashedPassword = passwordEncoder.encode(dto.getNewPassword());

        changepassword.updatePassword(dto.getUserId(), newHashedPassword);

        sendPasswordChangeEmail(
                changepassword.getEmail(dto.getUserId()),
                dto.getNewPassword());

        return "success";
    }
    
    public void sendPasswordChangeEmail(String toEmail, String newPassword) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your password has been changed");
        message.setText(
            "Hello,\n\n" +
            "Your account "+ toEmail +" password was just changed. Your new password is:\n\n" +
            newPassword + "\n\n" +
            "Thank you.\n\n" 
        );
        mailSender.send(message);
    }
}