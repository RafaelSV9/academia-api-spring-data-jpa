package com.rafaelsv9.academia.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex, HttpServletRequest req) {
    var body = new ApiError(LocalDateTime.now(), 404, "Not Found", ex.getMessage(), req.getRequestURI(), List.of());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
  }

  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<ApiError> handleBadRequest(BadRequestException ex, HttpServletRequest req) {
    var body = new ApiError(LocalDateTime.now(), 400, "Bad Request", ex.getMessage(), req.getRequestURI(), List.of());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
    List<ApiError.FieldErrorItem> fields = ex.getBindingResult().getFieldErrors().stream()
        .map(fe -> new ApiError.FieldErrorItem(fe.getField(), fe.getDefaultMessage()))
        .toList();

    var body = new ApiError(LocalDateTime.now(), 400, "Bad Request", "Falha de validação", req.getRequestURI(), fields);
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<ApiError> handleConstraint(DataIntegrityViolationException ex, HttpServletRequest req) {
    var msg = "Violação de integridade (verifique campos únicos como CPF ou matrícula duplicada).";
    var body = new ApiError(LocalDateTime.now(), 409, "Conflict", msg, req.getRequestURI(), List.of());
    return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
    var body = new ApiError(LocalDateTime.now(), 500, "Internal Server Error", "Erro inesperado", req.getRequestURI(), List.of());
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
  }
}
