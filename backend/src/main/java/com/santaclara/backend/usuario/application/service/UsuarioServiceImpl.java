package com.santaclara.backend.usuario.application.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.santaclara.backend.usuario.application.dto.RegistroUsuarioRequest;
import com.santaclara.backend.usuario.application.dto.UsuarioResponse;
import com.santaclara.backend.usuario.application.exception.RolNoEncontradoException;
import com.santaclara.backend.usuario.application.exception.UsuarioDuplicadoException;
import com.santaclara.backend.usuario.domain.NombreRol;
import com.santaclara.backend.usuario.domain.Rol;
import com.santaclara.backend.usuario.domain.Usuario;
import com.santaclara.backend.usuario.repository.RolRepository;
import com.santaclara.backend.usuario.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(
        UsuarioRepository usuarioRepository,
        RolRepository rolRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UsuarioResponse registrarCiudadano(RegistroUsuarioRequest request) {

        String emailNormalizado = request.email()
            .trim()
            .toLowerCase(Locale.ROOT);

        String dniNormalizado = request.dni().trim();

        if (usuarioRepository.existsByEmailIgnoreCase(emailNormalizado)) {
            throw new UsuarioDuplicadoException(
                "Ya existe un usuario registrado con ese correo"
            );
        }

        if (usuarioRepository.existsByDni(dniNormalizado)) {
            throw new UsuarioDuplicadoException(
                "Ya existe un usuario registrado con ese DNI"
            );
        }

        Rol rolCiudadano = rolRepository
            .findByNombre(NombreRol.CIUDADANO)
            .orElseThrow(() -> new RolNoEncontradoException(
                "El rol CIUDADANO no está registrado"
            ));

        String claveCifrada = passwordEncoder.encode(request.clave());

        Usuario usuario = new Usuario(
            request.nombres().trim(),
            request.apellidos().trim(),
            dniNormalizado,
            emailNormalizado,
            claveCifrada,
            rolCiudadano
        );

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return new UsuarioResponse(
            usuarioGuardado.getId(),
            usuarioGuardado.getNombres(),
            usuarioGuardado.getApellidos(),
            usuarioGuardado.getDni(),
            usuarioGuardado.getEmail(),
            usuarioGuardado.getRol().getNombre(),
            usuarioGuardado.isActivo(),
            usuarioGuardado.getFechaRegistro()
        );
    }
}