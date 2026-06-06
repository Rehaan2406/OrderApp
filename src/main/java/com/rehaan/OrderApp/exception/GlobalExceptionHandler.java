package com.rehaan.OrderApp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            OrderNotFoundException.class)
    public ResponseEntity<?> handleNotFound(
            OrderNotFoundException ex) {

        Map<String,Object> error =
                new HashMap<>();

        error.put(
                "timestamp",
                LocalDateTime.now());

        error.put(
                "message",
                ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    @ExceptionHandler(
            InvalidOrderStateException.class)
    public ResponseEntity<?> handleState(
            InvalidOrderStateException ex) {

        Map<String,Object> error =
                new HashMap<>();

        error.put(
                "timestamp",
                LocalDateTime.now());

        error.put(
                "message",
                ex.getMessage());

        return ResponseEntity
                .badRequest()
                .body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneral(
            Exception ex) {

        Map<String,Object> error =
                new HashMap<>();

        error.put(
                "timestamp",
                LocalDateTime.now());

        error.put(
                "message",
                ex.getMessage());

        return ResponseEntity
                .internalServerError()
                .body(error);
    }
}