package com.Point72.LibraryManagement.exception;

/**
 * InvalidOperationException - Exception thrown when an operation is invalid
 */
public class InvalidOperationException extends RuntimeException {

    public InvalidOperationException(String message) {
        super(message);
    }

    public InvalidOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}

