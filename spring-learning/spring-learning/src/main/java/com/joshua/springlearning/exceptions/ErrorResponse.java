package com.joshua.springlearning.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse {
  // data fields
  private final LocalDateTime timestamp;
  private final boolean success;
  private final int status;
  private final String error;
  private final String message;
  private final String path;

  public ErrorResponse(LocalDateTime timestamp, boolean success, int status, String error, String message, String path) {
    this.timestamp = timestamp;
    this.success = success;
    this.status = status;
    this.error = error;
    this.message = message;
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

  public String getPath() {
    return path;
  }

  
}
