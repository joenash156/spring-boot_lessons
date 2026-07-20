package com.joshua.springlearning.exceptions;

public class BookNotFoundException extends RuntimeException {
  
  public BookNotFoundException(String message) {
    super(message);
  }
}
