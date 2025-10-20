package com.kaiburr.taskmanager.exception;

public class UnsafeCommandException extends RuntimeException {
    
    public UnsafeCommandException(String message) {
        super(message);
    }
    
    public UnsafeCommandException(String message, Throwable cause) {
        super(message, cause);
    }
}