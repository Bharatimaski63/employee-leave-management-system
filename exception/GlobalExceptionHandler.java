
package com.example.leavemanagement.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle invalid input - HTTP 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("error", "Bad Request");
        response.put("message", "Invalid input details");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    // Handle duplicate email and other status errors
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleResponseStatus(
            ResponseStatusException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("error", "Request Failed");
        response.put("message",
                ex.getReason() != null
                        ? ex.getReason()
                        : "Request failed");

        return ResponseEntity.status(ex.getStatusCode())
                .body(response);
    }

    // Handle other bad requests - HTTP 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(
            IllegalArgumentException ex) {

        Map<String, String> response = new HashMap<>();
        response.put("error", "Bad Request");
        response.put("message",
                ex.getMessage() != null
                        ? ex.getMessage()
                        : "Invalid request");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    // Handle unexpected errors - HTTP 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneral(
            Exception ex) {

        Map<String, String> response = new HashMap<>();
        response.put("error", "Internal Server Error");
        response.put("message", "An unexpected error occurred");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}
