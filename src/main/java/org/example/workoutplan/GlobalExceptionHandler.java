package org.example.workoutplan;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> catchAll(Exception exception) {
        return APICommunication.makeAPIErrorResponse("An unexpected error occurred: " + exception.getMessage(), exception, 500);
    }
}
