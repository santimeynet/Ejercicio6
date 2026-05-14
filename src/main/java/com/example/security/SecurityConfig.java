package com.example.security;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Bean
public class SecurityConfig {
@Bean
SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
 return http.authorizeHttpRequests(auth -> auth
   .requestMatchers("/api/auth/**").permitAll()
   .requestMatchers(org.springframework.http.HttpMethod.GET,"/api/turnos").hasAnyRole("MEDICO","ADMIN")
   .anyRequest().authenticated()).build();
}}