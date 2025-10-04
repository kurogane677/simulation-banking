package com.simulation.banking.commons.controllers;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import com.simulation.banking.commons.models.responses.WebResponse;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.ServletException;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ErrorController {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> constraionViolation(ConstraintViolationException exception){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(WebResponse.<String>builder().errors(exception.getMessage()).build());
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Object> statusexception(ResponseStatusException exception){
        return ResponseEntity.status(exception.getStatusCode()).body(WebResponse.<String>builder().errors(exception.getReason()).build());
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Object> tokenExpired(ExpiredJwtException exception){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(WebResponse.<String>builder().errors("Token expired").build());
    }

    @ExceptionHandler(Exception.class) // Catch other unhandled exceptions
    public ResponseEntity<Object> handleGenericException(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(WebResponse.<String>builder().errors("An unexpected error occurred.").build());
    }

    @ExceptionHandler(ServletException.class) // Catch other unhandled exceptions
    public ResponseEntity<Object> servletException(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(WebResponse.<String>builder().errors("An unexpected error occurred.").build());
    }

    @ExceptionHandler(IOException.class) // Catch other unhandled exceptions
    public ResponseEntity<Object> ioException(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(WebResponse.<String>builder().errors("An unexpected error occurred.").build());
    }
}
