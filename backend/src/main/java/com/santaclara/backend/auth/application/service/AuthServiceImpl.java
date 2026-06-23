package com.santaclara.backend.auth.application.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.santaclara.backend.auth.application.dto.LoginRequest;
import com.santaclara.backend.auth.application.dto.LoginResponse;
import com.santaclara.backend.auth.application.exception.CredencialesInvalidasException;
import com.santaclara.backend.usuario.domain.Usuario;
import com.santaclara.backend.usuario.repository.UsuarioRepository;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(
        UsuarioRepository usuarioRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponse iniciarSesion(LoginRequest request) {

        String emailNormalizado = request.email()
            .trim()
            .toLowerCase(Locale.ROOT);

        Usuario usuario = usuarioRepository
            .findByEmailIgnoreCase(emailNormalizado)
            .orElseThrow(CredencialesInvalidasException::new);

        boolean claveCorrecta = passwordEncoder.matches(
            request.clave(),
            usuario.getClaveHash()
        );

        if (!usuario.isActivo() || !claveCorrecta) {
            throw new CredencialesInvalidasException();
        }

        return new LoginResponse(
            usuario.getId(),
            usuario.getNombres(),
            usuario.getApellidos(),
            usuario.getEmail(),
            usuario.getRol().getNombre()
        );
    }
}