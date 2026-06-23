package com.santaclara.backend.common.error;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.santaclara.backend.usuario.application.exception.RolNoEncontradoException;
import com.santaclara.backend.usuario.application.exception.UsuarioDuplicadoException;
import com.santaclara.backend.auth.application.exception.CredencialesInvalidasException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsuarioDuplicadoException.class)
    public ResponseEntity<ApiErrorResponse> manejarUsuarioDuplicado(
        UsuarioDuplicadoException exception,
        HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.CONFLICT;

        ApiErrorResponse response = new ApiErrorResponse(
            Instant.now(),
            status.value(),
            status.getReasonPhrase(),
            exception.getMessage(),
            request.getRequestURI(),
            Map.of()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(RolNoEncontradoException.class)
    public ResponseEntity<ApiErrorResponse> manejarRolNoEncontrado(
        RolNoEncontradoException exception,
        HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        ApiErrorResponse response = new ApiErrorResponse(
            Instant.now(),
            status.value(),
            status.getReasonPhrase(),
            exception.getMessage(),
            request.getRequestURI(),
            Map.of()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> manejarValidaciones(
        MethodArgumentNotValidException exception,
        HttpServletRequest request
    ) {
        Map<String, String> errores = new LinkedHashMap<>();

        exception.getBindingResult()
            .getFieldErrors()
            .forEach(error ->
                errores.putIfAbsent(
                    error.getField(),
                    error.getDefaultMessage()
                )
            );

        HttpStatus status = HttpStatus.BAD_REQUEST;

        ApiErrorResponse response = new ApiErrorResponse(
            Instant.now(),
            status.value(),
            status.getReasonPhrase(),
            "Existen datos inválidos en la solicitud",
            request.getRequestURI(),
            errores
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(CredencialesInvalidasException.class)
    public ResponseEntity<ApiErrorResponse> manejarCredencialesInvalidas(
            CredencialesInvalidasException exception,
            HttpServletRequest request
        ) {
            HttpStatus status = HttpStatus.UNAUTHORIZED;

            ApiErrorResponse response = new ApiErrorResponse(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                exception.getMessage(),
                request.getRequestURI(),
                Map.of()
            );

        return ResponseEntity.status(status).body(response);
    }
}