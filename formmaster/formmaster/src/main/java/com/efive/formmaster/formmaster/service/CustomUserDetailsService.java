package com.efive.formmaster.formmaster.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.IndexRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private IndexRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // username param here is actually the email value (see IndexRepository queries)
        Users user = repo.findUserByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException("User not found : " + username);
        }

        String roleName = repo.findRoleByUsername(username);

        if (roleName == null || roleName.trim().isEmpty()) {
            roleName = "ROLE_USER";
        }

        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }

        return User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(Collections.singletonList( new SimpleGrantedAuthority(roleName)))
                .disabled(user.getActive() == 0)
                .build();
    }
}
