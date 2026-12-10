
package com.dhyey.ems.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.List;

@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(ApiExceptionHandler.class);

    // Employee not found - HTTP 404
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleEmployeeNotFound(
            EmployeeNotFoundException exception
    ) {
        logger.warn(
                "Employee not found | Trace ID: {} | Reason: {}",
                MDC.get("traceId"),
                exception.getMessage()
        );

        return errorResponse(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );
    }

    // Duplicate employee data - HTTP 409
    @ExceptionHandler(DuplicateEmployeeDataException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateEmployeeData(
            DuplicateEmployeeDataException exception
    ) {
        logger.warn(
                "Duplicate employee data | Trace ID: {} | Reason: {}",
                MDC.get("traceId"),
                exception.getMessage()
        );

        return errorResponse(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );
    }

    // Business rule violation - HTTP 400
    @ExceptionHandler(BusinessRuleViolationException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessRuleViolation(
            BusinessRuleViolationException exception
    ) {
        logger.warn(
                "Business rule violation | Trace ID: {} | Reason: {}",
                MDC.get("traceId"),
                exception.getMessage()
        );

        return errorResponse(
                HttpStatus.BAD_REQUEST,
                exception.getMessage()
        );
    }

    // Validation errors - HTTP 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(
            MethodArgumentNotValidException exception
    ) {

        List<String> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + ": " + error.getDefaultMessage()
                )
                .toList();

        logger.warn(
                "Validation failed | Trace ID: {} | Errors: {}",
                MDC.get("traceId"),
                errors
        );

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "status", 400,
                        "message", "Validation failed",
                        "errors", errors
                ));
    }

    // Missing request parameter - HTTP 400
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, Object>> handleMissingParameter(
            MissingServletRequestParameterException exception
    ) {
        logger.warn(
                "Missing request parameter | Trace ID: {} | Reason: {}",
                MDC.get("traceId"),
                exception.getMessage()
        );

        return errorResponse(
                HttpStatus.BAD_REQUEST,
                exception.getMessage()
        );
    }

    // Unexpected errors - HTTP 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(
            Exception exception
    ) {
        logger.error(
                "Unexpected application error | Trace ID: {} | Exception: {}",
                MDC.get("traceId"),
                exception.getMessage(),
                exception
        );

        return errorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred"
        );
    }

    // Common error response structure
    private ResponseEntity<Map<String, Object>> errorResponse(
            HttpStatus status,
            String message
    ) {
        return ResponseEntity
                .status(status)
                .body(Map.of(
                        "status", status.value(),
                        "message", message
                ));
    }
}
