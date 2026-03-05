package com.rafaelsv9.academia.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ApiError(
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    String path,
    List<FieldErrorItem> fields
) {
  public record FieldErrorItem(String field, String message) {}
}
