package com.intro.SpringIntro.advices;

import com.intro.SpringIntro.Exception.EmptyListException;
import com.intro.SpringIntro.Exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse> handleNoSuchElement(NoSuchElementException exception){
        return response(exception.getMessage(),HttpStatus.NOT_FOUND.value());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException exception){
        return response(exception.getMessage(),HttpStatus.NOT_FOUND.value());
    }

    @ExceptionHandler(EmptyListException.class)
    public ResponseEntity<ErrorResponse> handleEmptyList(EmptyListException exception){
        return response(exception.getMessage(),HttpStatus.NOT_FOUND.value());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleInternalServerError(Exception exception){
        return response(exception.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR.value());
    }

    private ResponseEntity<ErrorResponse> response(String message,Integer statusCode){
        ErrorResponse error = ErrorResponse.builder()
                .message(message)
                .time(LocalDateTime.now())
                .statusCode(statusCode)
                .build();

        return new ResponseEntity<>(error, HttpStatusCode.valueOf(statusCode));
    }
}
