package com.efive.formmaster.formmaster.restcontroller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efive.formmaster.formmaster.dto.LoginRequest;
import com.efive.formmaster.formmaster.dto.LoginResponse;
import com.efive.formmaster.formmaster.service.AuthService;
import com.efive.formmaster.formmaster.service.TokenBlacklistService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthRestController {

    @Autowired
    private AuthService authService;
    @Autowired
    private TokenBlacklistService tokenBlacklistService;
    
    private static final long COOKIE_MAX_AGE_SECONDS = 24L * 60 * 60; // 24 hours

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {

        try {
            LoginResponse response = authService.login(request);

            ResponseCookie cookie = ResponseCookie.from("jwt", response.getToken())
                    .httpOnly(true)
                    .secure(false) // set to true once the app is served over HTTPS
                    .path("/")
                    .maxAge(COOKIE_MAX_AGE_SECONDS)
                    .sameSite("Strict")
                    .build();

            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(response);

        } catch (DisabledException ex) {
            return ResponseEntity.status(401).body(Map.of("error", "Account is inactive"));
        } catch (Exception ex) {
        //	ex.printStackTrace();
            return ResponseEntity.status(401).body(Map.of("error", "Invalid username or password"));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@CookieValue(value = "jwt", required = false) String token) {

    	
    	 if (token != null) {
    	        tokenBlacklistService.blacklistToken(token);
    	    }
    	
        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(Map.of("message", "Logged out"));
    }
}
