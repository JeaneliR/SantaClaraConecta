package com.santaclara.backend.auth.application.dto;

import com.santaclara.backend.usuario.domain.NombreRol;

public record LoginResponse(
    Long id,
    String nombres,
    String apellidos,
    String email,
    NombreRol rol
) {
}