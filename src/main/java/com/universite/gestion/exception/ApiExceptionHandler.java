package com.universite.gestion.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> gererDoublon(DataIntegrityViolationException ex) {
        return Map.of("message", "Cet email est déjà utilisé");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> gererValidation(MethodArgumentNotValidException ex) {
        FieldError erreur = ex.getBindingResult().getFieldErrors().get(0);
        return Map.of("message", erreur.getDefaultMessage());
    }
}