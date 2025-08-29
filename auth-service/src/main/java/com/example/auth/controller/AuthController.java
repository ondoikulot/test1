package com.example.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.AuthLoginRequestDto;
import com.example.auth.dto.AuthSignupRequestDto;
import com.example.auth.service.AuthLoginService;
import com.example.auth.service.AuthSignupService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthLoginService loginService;

    @Autowired
    private AuthSignupService signupService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody AuthSignupRequestDto user) {
        return signupService.signup(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthLoginRequestDto user) {
        return loginService.authenticate(user);
    }
}
