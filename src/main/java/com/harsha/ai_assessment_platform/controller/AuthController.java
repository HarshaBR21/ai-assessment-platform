package com.harsha.ai_assessment_platform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.config.JwtUtil;
import com.harsha.ai_assessment_platform.dto.LoginRequest;
import com.harsha.ai_assessment_platform.dto.LoginResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        String token = jwtUtil.generateToken(request.getEmail());

        return new LoginResponse(token);
    }
}