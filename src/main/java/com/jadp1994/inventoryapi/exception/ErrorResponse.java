package com.jadp1994.inventoryapi.exception;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
public class ErrorResponse {

    private final LocalDateTime timestamp;
    private final int status;
    private final String error;
    private final String message;
    private final String path;
    private Map<String, String> errors;

    public ErrorResponse(int status, String error, String message, String path) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.errors = Map.of();
    }

    public ErrorResponse(
            int status,
            String error,
            String message,
            String path,
            Map<String, String> errors) {

        this(status, error, message, path);
        this.errors = errors == null ? Map.of() : errors;
    }
}
