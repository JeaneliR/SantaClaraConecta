package com.santaclara.backend.usuario.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.santaclara.backend.usuario.application.dto.RegistroUsuarioRequest;
import com.santaclara.backend.usuario.application.dto.UsuarioResponse;
import com.santaclara.backend.usuario.application.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponse> registrarCiudadano(
        @Valid @RequestBody RegistroUsuarioRequest request
    ) {
        UsuarioResponse usuarioRegistrado =
            usuarioService.registrarCiudadano(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(usuarioRegistrado);
    }
}