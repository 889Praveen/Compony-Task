package com.efive.formmaster.formmaster.config;

import com.efive.formmaster.formmaster.security.CustomAccessDeniedHandler;
import com.efive.formmaster.formmaster.security.CustomAuthenticationEntryPoint;
import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    @Autowired
    private CustomAuthenticationEntryPoint authenticationEntryPoint;
    @Autowired
    private CustomAccessDeniedHandler accessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
            	    .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
            	    .requestMatchers(
            	        "/",
            	        "/auth/**",
            	        "/assets/**",
            	        "/css/**",
            	        "/js/**",
            	        "/images/**",
            	        "/WEB-INF/**",
            	        "/api/reset-password"
            	   
            	    ).permitAll()
            	    
            	    .requestMatchers("/fill_forms/**", "/completed_forms/**", "/profile/**")
            	        .hasAnyRole("ADMIN", "CLIENT")
            	    
            	    .requestMatchers("/master_users/**", "/master_form/**")
            	        .hasRole("ADMIN")
            	    
            	    .requestMatchers("/api/forms/**", "/api/questions/**", "/api/options/**", "/api/users/**")
            	        .hasRole("ADMIN")
            	 
            	    .requestMatchers("/api/fill-form/**", "/api/profile/**")
            	        .hasAnyRole("ADMIN", "CLIENT")
            	    .anyRequest().authenticated()
            	)
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(authenticationEntryPoint)
                .accessDeniedHandler(accessDeniedHandler)
            )
            .httpBasic(httpBasic -> httpBasic.disable())
            .formLogin(formLogin -> formLogin.disable())
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}