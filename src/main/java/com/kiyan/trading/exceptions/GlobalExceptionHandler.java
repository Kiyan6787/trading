package com.kiyan.trading.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {

    @ExceptionHandler(EmailExistsException.class)
    public ResponseEntity<Map<String,String>> handleEmailExistsException(EmailExistsException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Email already exists");
        errors.put("details", ex.getMessage());
        return ResponseEntity.badRequest().body(errors);
    }
}
