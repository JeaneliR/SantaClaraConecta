package com.santaclara.backend.auth.application.service;

import com.santaclara.backend.auth.application.dto.LoginRequest;
import com.santaclara.backend.auth.application.dto.LoginResponse;

public interface AuthService {

    LoginResponse iniciarSesion(LoginRequest request);
}