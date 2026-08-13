package com.Management.HRMS.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(ResourceNotFoundException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Time Stamp", LocalDateTime.now());
        errorResponse.put("Status", HttpStatus.NOT_FOUND.value());
        errorResponse.put("Error", "NOT FOUND");
        errorResponse.put("Message", exception.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(BadRequestException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Time Stamp", LocalDateTime.now());
        errorResponse.put("Status", HttpStatus.BAD_REQUEST.value());
        errorResponse.put("Error", "Bad Request");
        errorResponse.put("Message", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler( DuplicateResourceException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateResourceException( DuplicateResourceException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Time Stamp", LocalDateTime.now());
        errorResponse.put("Status", HttpStatus.CONFLICT.value());
        errorResponse.put("Error", "DUPLICATE");
        errorResponse.put("Message", exception.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleMethodNotAllowed(Exception exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Time Stamp : ", LocalDateTime.now());
        errorResponse.put("Status : ", HttpStatus.METHOD_NOT_ALLOWED.value());
        errorResponse.put("error  : ", "METHOD NOT ALLOWED ON THIS END-POINT");
        errorResponse.put("Message : ", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequestException(IllegalArgumentException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Time Stamp : ", LocalDateTime.now());
        errorResponse.put("Status : ", HttpStatus.BAD_REQUEST.value());
        errorResponse.put("error  : ", "NOT FOUND");
        errorResponse.put("Message : ", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(MethodArgumentNotValidException exception) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Time Stamp", LocalDateTime.now());
        errorResponse.put("Status", HttpStatus.BAD_REQUEST.value());
        errorResponse.put("Error", "Validation Failed");
        errorResponse.put("Message", exception.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    public static class ResourceNotFoundException extends RuntimeException {

        public ResourceNotFoundException(String message) {
            super(message);
        }
    }
    public static class DuplicateResourceException extends RuntimeException {

        public DuplicateResourceException(String message) {
            super(message);
        }
    }

    public static class BadRequestException extends RuntimeException {
        public BadRequestException(String message) {
            super(message);
        }
    }
}
