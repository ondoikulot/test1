package com.example.auth.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth.dto.AuthSignupRequestDto;
import com.example.auth.entity.AuthEntity;
import com.example.auth.repository.AuthUserRepository;

@Service
public class AuthSignupService {

    private static final String LOGIN_SUCCESS = "Login Successful";
    private static final String LOGIN_FAIL = "Login Failed: Invalid Credentials";

    @Autowired
    private AuthUserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ResponseEntity<?> signup(AuthSignupRequestDto user) {

        // Authentication logic here
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            java.util.Map<String, Object> response = new java.util.HashMap<>();
            response.put("message", "Username already exists");
            response.put("status", "fail");
            response.put("dateTime", LocalDateTime.now());
            return ResponseEntity.badRequest().body(response);
        }
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            java.util.Map<String, Object> response = new java.util.HashMap<>();
            response.put("message", "Email already exists");
            response.put("status", "fail");
            response.put("dateTime", LocalDateTime.now());
            return ResponseEntity.badRequest().body(response);
        }

        final AuthEntity authEntity = new AuthEntity();
        authEntity.setUsername(user.getUsername());
        authEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        authEntity.setEmail(user.getEmail());
        authEntity.setRole(user.getRole());
        authEntity.setCreatedDateTime(LocalDateTime.now());
        userRepository.save(authEntity);
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("message", "User registered successfully");
        response.put("status", "success");
        response.put("dateTime", LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
}