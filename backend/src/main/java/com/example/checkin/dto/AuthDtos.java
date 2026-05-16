package com.example.checkin.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

public class AuthDtos {
    @Data
    public static class LoginRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
    }

    @Data
    public static class RegisterRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
        private String fullName;
        private String role; // "ADMIN" or "STUDENT"
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String username;
        private String role;
        
        public AuthResponse(String token, String username, String role) {
            this.token = token;
            this.username = username;
            this.role = role;
        }
    }
}
