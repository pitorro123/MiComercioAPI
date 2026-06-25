package com.example.ComercioAPP.configuracion;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class ManejadorGlobalErrores {

    // 1. Captura errores de validación @Valid
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidacion(
            MethodArgumentNotValidException ex) {

        Map<String, Object> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String nombreCampo = ((FieldError) error).getField();
            String mensaje = error.getDefaultMessage();
            errores.put(nombreCampo, mensaje);
        });

        Map<String, Object> response = new HashMap<>();
        response.put("codigo", HttpStatus.BAD_REQUEST.value());
        response.put("errores", errores);

        return ResponseEntity.badRequest().body(response);
    }

    // 2. Captura errores de "no encontrado" de los servicios
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> manejarResponseStatus(
            ResponseStatusException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("codigo", ex.getStatusCode().value());
        response.put("mensaje", ex.getReason());

        return ResponseEntity.status(ex.getStatusCode()).body(response);
    }
}