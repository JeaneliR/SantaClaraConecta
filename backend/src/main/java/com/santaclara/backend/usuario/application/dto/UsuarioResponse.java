package com.santaclara.backend.usuario.application.dto;

import java.time.LocalDateTime;

import com.santaclara.backend.usuario.domain.NombreRol;

public record UsuarioResponse(
    Long id,
    String nombres,
    String apellidos,
    String dni,
    String email,
    NombreRol rol,
    boolean activo,
    LocalDateTime fechaRegistro
) {
}