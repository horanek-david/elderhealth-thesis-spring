package com.thesis.elderhealth.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExists(UserAlreadyExistsException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "FAILED"); 
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(LoginMismatchException.class)
    public ResponseEntity<Map<String, Object>> handlePasswordMismatchException(LoginMismatchException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "ERROR"); 
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(MedicineAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleMedicineAlreadyExistsException(MedicineAlreadyExistsException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "FAILED"); 
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(RoleDoesntMatchException.class)
    public ResponseEntity<Map<String, Object>> handleRoleDoesntMatchException(RoleDoesntMatchException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", "ERROR"); 
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }

}