package com.example.greentrace.controller;

import com.example.greentrace.dto.AuthRequestDTO;
import com.example.greentrace.dto.AuthResponseDTO;
import com.example.greentrace.dto.RegisterDTO;
import com.example.greentrace.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public AuthResponseDTO register(@RequestBody RegisterDTO dto) {
        return authService.register(dto);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody AuthRequestDTO dto) {
        return authService.login(dto);
    }
}