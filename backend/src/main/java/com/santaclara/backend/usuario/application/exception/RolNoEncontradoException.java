package com.santaclara.backend.usuario.application.exception;

public class RolNoEncontradoException extends RuntimeException {

    public RolNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}