package org.example.raulcruzevaluation.Exception.Exceptions;

// This exception is for @Valid requirements

public class MethodArgumentNotValidException extends RuntimeException {
    public MethodArgumentNotValidException(String message) {
        super(message);
    }
}
