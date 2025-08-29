package com.example.auth.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth.dto.AuthFailResponseDto;
import com.example.auth.dto.AuthLoginRequestDto;
import com.example.auth.dto.AuthSuccessResponseDto;
import com.example.auth.entity.AuthEntity;
import com.example.auth.repository.AuthUserRepository;
import com.example.auth.security.JwtUtil;
import com.example.auth.util.DateTimeUtil;

@Service
public class AuthLoginService {

    private static final String LOGIN_SUCCESS = "Login Successful";
    private static final String LOGIN_FAIL = "Login Failed: Invalid Credentials";

    @Autowired
    private AuthUserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ResponseEntity<?> authenticate(AuthLoginRequestDto user) {
        final DateTimeUtil dateTimeUtil = new DateTimeUtil();

        // Authentication logic here
        Optional<AuthEntity> found = userRepository.findByUsername(user.getUsername());
        if (found.isEmpty() || !passwordEncoder.matches(user.getPassword(), found.get().getPassword())) {

            // Convert last login date time to formattted string
            final String foramttedDateNow = dateTimeUtil.formatDateTime(LocalDateTime.now());

            // Build response with fail message
            final AuthFailResponseDto response = new AuthFailResponseDto();
            response.setMessage(LOGIN_FAIL);
            response.setLastLoginDateTime(foramttedDateNow);
            
            return ResponseEntity.status(401).body(response);
        }

        // Authenticate user login
        AuthEntity existingUser = found.get();
        existingUser.setLastLoginDateTime(java.time.LocalDateTime.now());
        userRepository.save(existingUser);
        String token = jwtUtil.generateToken(user.getUsername());

        // COnvert last login date time to formattted string
        String formattedLastLogin = dateTimeUtil.formatDateTime(existingUser.getLastLoginDateTime());

        // Build response with non-sensitive user details
        AuthSuccessResponseDto response = new AuthSuccessResponseDto();
        response.setUsername(existingUser.getUsername());
        response.setEmail(existingUser.getEmail());
        response.setRole(existingUser.getRole());
        response.setLastLoginDateTime(formattedLastLogin);
        response.setToken(token);
        response.setMessage(LOGIN_SUCCESS);

        return ResponseEntity.ok(response);
    }
}