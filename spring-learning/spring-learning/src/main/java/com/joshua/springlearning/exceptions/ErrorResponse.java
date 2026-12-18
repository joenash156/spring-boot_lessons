package com.joshua.springlearning.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {
  // data fields
  private final LocalDateTime timestamp;
  private final boolean success;
  private final int status;
  private final String error;
  private final String message;
  private final Map<String, String> fieldErrors;
  private final String path;


  public ErrorResponse(LocalDateTime timestamp, boolean success, int status, String error, String message, String path) {
    this.timestamp = timestamp;
    this.success = success;
    this.status = status;
    this.error = error;
    this.message = message;
    this.fieldErrors = null;
    this.path = path;
  }

  public ErrorResponse(LocalDateTime timestamp, boolean success, int status, String error, String message, Map<String, String> fieldErrors, String path) {
    this.timestamp = timestamp;
    this.success = success;
    this.status = status;
    this.error = error;
    this.message = message;
    this.fieldErrors = fieldErrors;
    this.path = path;
  }


  // getters

  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  public boolean isSuccess() {
    return success;
  }

  public int getStatus() {
    return status;
  }

  public String getError() {
    return error;
  }

  public String getMessage() {
    return message;
  }

  public Map<String, String> getFieldErrors() {
    return fieldErrors;
  }

  public String getPath() {
    return path;
  }

  
}
