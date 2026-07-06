package com.neotec.rest.api.app.ms_solicitudes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {


    @ExceptionHandler
    public ResponseEntity<Map<String, Object>> controladorNoEncontrado(RecursoNoEncontradoException ex) {

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("timestamp", LocalDateTime.now());
        respuesta.put("error", ex.getMessage());
        return new ResponseEntity<>(respuesta, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<Map<String, Object>> controladorValidaciones(MethodArgumentNotValidException ex) {

        Map<String, Object> respuesta = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(
                error -> respuesta.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(respuesta, HttpStatus.BAD_REQUEST);
    }
}
