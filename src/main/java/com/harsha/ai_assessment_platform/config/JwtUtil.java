package com.harsha.ai_assessment_platform.config;

public class JwtUtil {

    private static final String SECRET_KEY = "Harsha@123";

    public String generateToken(String username) {
        return "TOKEN_" + username;
    }

    public boolean validateToken(String token) {
        return token.startsWith("TOKEN_");
    }
}