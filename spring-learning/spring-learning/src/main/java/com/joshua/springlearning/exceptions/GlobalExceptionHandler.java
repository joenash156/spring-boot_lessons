package com.joshua.springlearning.exceptions;

import java.time.LocalDateTime;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  // method to handle book exception in response body 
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
  
}
