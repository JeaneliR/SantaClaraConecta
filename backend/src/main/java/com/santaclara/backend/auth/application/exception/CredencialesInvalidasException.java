package com.santaclara.backend.auth.application.exception;

public class CredencialesInvalidasException extends RuntimeException {

    public CredencialesInvalidasException() {
        super("El correo o la contraseña son incorrectos");
    }
}