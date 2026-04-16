package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.LoginRequestDTO;
import com.project.Diagnose.entity.dto.RegisterRequestDTO;
import com.project.Diagnose.entity.dto.UserResponseDTO;
import com.project.Diagnose.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Endpoint: POST /api/auth/register
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody RegisterRequestDTO request) {
        UserResponseDTO registeredUser = authService.register(request);
        return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
    }

    // Endpoint: POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequestDTO request) {
        String token = authService.login(request);
        // Trả về chuỗi Token cho client (WordPress/React) lưu vào LocalStorage
        return ResponseEntity.ok(token);
    }
}