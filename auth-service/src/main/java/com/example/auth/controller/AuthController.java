package com.example.auth.controller;

import com.example.auth.entity.AuthUser;
import com.example.auth.repository.AuthUserRepository;
import com.example.auth.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthUserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody AuthUser user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            java.util.Map<String, Object> response = new java.util.HashMap<>();
            response.put("message", "Username already exists");
            response.put("status", "fail");
            response.put("dateTime", java.time.LocalDateTime.now());
            return ResponseEntity.badRequest().body(response);
        }
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            java.util.Map<String, Object> response = new java.util.HashMap<>();
            response.put("message", "Email already exists");
            response.put("status", "fail");
            response.put("dateTime", java.time.LocalDateTime.now());
            return ResponseEntity.badRequest().body(response);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreatedDateTime(java.time.LocalDateTime.now());
        userRepository.save(user);
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("message", "User registered successfully");
        response.put("status", "success");
        response.put("dateTime", java.time.LocalDateTime.now());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthUser user) {
        Optional<AuthUser> found = userRepository.findByUsername(user.getUsername());
        if (found.isEmpty() || !passwordEncoder.matches(user.getPassword(), found.get().getPassword())) {
            java.util.Map<String, Object> response = new java.util.HashMap<>();
            response.put("message", "Login failed: Invalid credentials");
            response.put("loginDateTime", java.time.LocalDateTime.now());
            return ResponseEntity.status(401).body(response);
        }
        AuthUser existingUser = found.get();
        existingUser.setLastLoginDateTime(java.time.LocalDateTime.now());
        userRepository.save(existingUser);
        String token = jwtUtil.generateToken(user.getUsername());

        // Build response with non-sensitive user details
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("username", existingUser.getUsername());
        response.put("email", existingUser.getEmail());
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
        String formattedLastLogin = existingUser.getLastLoginDateTime() != null ? existingUser.getLastLoginDateTime().format(formatter) : null;
        response.put("lastLoginDateTime", formattedLastLogin);
        response.put("token", token);
        response.put("message", "Login successful");
        return ResponseEntity.ok(response);
    }
}
