package com.joshua.springlearning.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

  // method to handle book not found exception in response body 
  @ExceptionHandler(BookNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException exception, HttpServletRequest request) {

    ErrorResponse errorResponse = new ErrorResponse(
      LocalDateTime.now(), 
      false, 
      HttpStatus.NOT_FOUND.value(), 
      HttpStatus.NOT_FOUND.getReasonPhrase(), 
      exception.getMessage(), 
      request.getRequestURI()
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
  }

  // method to handler create user validation error in request body
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException exception, HttpServletRequest request) {

    Map<String, String> errors = new HashMap<>();
    List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();

    for (FieldError fieldError : fieldErrors) {
      errors.put(fieldError.getField(), fieldError.getDefaultMessage());
    }

    // create error response
    ErrorResponse errorResponse = new ErrorResponse(
      LocalDateTime.now(), 
      false, 
      HttpStatus.BAD_REQUEST.value(), 
      HttpStatus.BAD_REQUEST.getReasonPhrase(), 
      "ERROR: Request validation failed",
      errors,
      request.getRequestURI()
    );

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
  }

  // method to handle user not found exception in response body
  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException exception, HttpServletRequest request) {
    ErrorResponse errorResponse = new ErrorResponse(
      LocalDateTime.now(), 
      false, 
      HttpStatus.NOT_FOUND.value(), 
      HttpStatus.NOT_FOUND.getReasonPhrase(), 
      exception.getMessage(), 
      request.getRequestURI()
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
  }
  
}
