package com.efive.formmaster.formmaster.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.dto.ForgotPasswordDto;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.ForgotPasswordRepository;

@Service
public class ForgotPasswordService {

    @Autowired
    private ForgotPasswordRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
	@Autowired
	private JavaMailSender mailSender;

    public String resetPassword(ForgotPasswordDto dto) {

        Optional<Users> user = repository.findByEmail(dto.getEmail());

        if (!user.isPresent()) {
            return "Email not found.";
        }
        
        if (user.get().getActive() != 1) {
            return "Your account is inactive. Please contact admin.";
        }
        
        if(dto.getNewPassword() == null || dto.getNewPassword().isEmpty())
        {
        	return "Please enter a New Password";
        }
        
        if(dto.getConfirmPassword()=="")
        {
        	return "Please Enter Repeat Password.";
        }
        
        if (dto.getNewPassword().length() < 8) {
            return "Password must be at least 8 characters long.";
        }
        
        if (dto.getNewPassword().length() > 20) {
        	return "Password cannot be more than 20 characters.";
        }
        
        String passwordRegex = "^(?=.*[A-Za-z])(?=.*\\d).{8,}$";

        if (!dto.getNewPassword().matches(passwordRegex)) {
            return "Password must contain at least one letter and one number.";
        }
        
        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            return "Passwords do not match.";
        }

        Users users = user.get();
        users.setPassword(passwordEncoder.encode(dto.getNewPassword()));

        repository.save(users);
        sendResetPasswordMail(users.getEmail(), dto.getNewPassword());
        return "Password reset successfully.";
    }
    
    
    public void sendResetPasswordMail(String email, String newPassword) {

        try {

            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(email);
            message.setSubject("Password Reset Successfully");

            message.setText(
                    "Hello,\n\n" +
                    "Your password has been reset successfully.\n\n" +
                    "Your Account "+ email +" \n New Password: " + newPassword + "\n\n" +
                    "Please login and change your password after signing in.\n\n" +
                    "Thank You."
            );

            mailSender.send(message);

        } catch (Exception e) {
            System.out.println("Invalid Email!");
        }
    }
    
    
    
}