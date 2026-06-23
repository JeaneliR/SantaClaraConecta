package com.santaclara.backend.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.santaclara.backend.auth.application.dto.LoginRequest;
import com.santaclara.backend.auth.application.dto.LoginResponse;
import com.santaclara.backend.auth.application.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> iniciarSesion(
        @Valid @RequestBody LoginRequest request
    ) {
        return ResponseEntity.ok(
            authService.iniciarSesion(request)
        );
    }
}