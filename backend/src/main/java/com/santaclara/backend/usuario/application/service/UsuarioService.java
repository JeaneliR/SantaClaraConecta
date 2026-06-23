package com.santaclara.backend.usuario.application.service;

import com.santaclara.backend.usuario.application.dto.RegistroUsuarioRequest;
import com.santaclara.backend.usuario.application.dto.UsuarioResponse;

public interface UsuarioService {

    UsuarioResponse registrarCiudadano(RegistroUsuarioRequest request);
}