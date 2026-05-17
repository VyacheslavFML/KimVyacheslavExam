package com.example.kimvyacheslavexam.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.FieldError;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class KimVyacheslavGlobalExceptionHandler {

    @ExceptionHandler(KimVyacheslavResourceNotFoundException.class)
    public ResponseEntity<KimVyacheslavErrorResponse> handleNotFound(
            KimVyacheslavResourceNotFoundException ex
    ) {

        KimVyacheslavErrorResponse error =
                new KimVyacheslavErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        "NOT_FOUND",
                        ex.getMessage(),
                        LocalDateTime.now()
                );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(KimVyacheslavBadRequestException.class)
    public ResponseEntity<KimVyacheslavErrorResponse> handleBadRequest(
            KimVyacheslavBadRequestException ex
    ) {

        KimVyacheslavErrorResponse error =
                new KimVyacheslavErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        "BAD_REQUEST",
                        ex.getMessage(),
                        LocalDateTime.now()
                );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(KimVyacheslavUnauthorizedException.class)
    public ResponseEntity<KimVyacheslavErrorResponse> handleUnauthorized(
            KimVyacheslavUnauthorizedException ex
    ) {

        KimVyacheslavErrorResponse error =
                new KimVyacheslavErrorResponse(
                        HttpStatus.UNAUTHORIZED.value(),
                        "UNAUTHORIZED",
                        ex.getMessage(),
                        LocalDateTime.now()
                );

        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getAllErrors()
                .forEach(error -> {

                    String field =
                            ((FieldError) error).getField();

                    String message =
                            error.getDefaultMessage();

                    errors.put(field, message);
                });

        return new ResponseEntity<>(
                errors,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<KimVyacheslavErrorResponse> handleGeneral(
            Exception ex
    ) {

        KimVyacheslavErrorResponse error =
                new KimVyacheslavErrorResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "INTERNAL_SERVER_ERROR",
                        ex.getMessage(),
                        LocalDateTime.now()
                );

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}