package com.efive.formmaster.formmaster.service;
import com.efive.formmaster.formmaster.dto.LoginRequest;
import com.efive.formmaster.formmaster.dto.LoginResponse;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.IndexRepository;
import com.efive.formmaster.formmaster.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private IndexRepository indexRepository;
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        String role = authentication.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .map(a -> a.replace("ROLE_", ""))
                .orElse("CLIENT");
        String token = jwtService.generateToken(request.getUsername(), role);
        Users user = indexRepository.findUserByUsername(request.getUsername());
        String firstName = user != null ? user.getFirst_name() : request.getUsername();
        
        return new LoginResponse(token, request.getUsername(), role, firstName);
    }
}