package com.example.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class AuthFailResponseDto {

    @JsonProperty("message")
    private String message;

    @JsonProperty("lastLoginDateTime")
    private String lastLoginDateTime;

    public AuthFailResponseDto() {}

    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getLastLoginDateTime() { return lastLoginDateTime; }
    public void setLastLoginDateTime(String lastLoginDateTime) { this.lastLoginDateTime = lastLoginDateTime; }
}