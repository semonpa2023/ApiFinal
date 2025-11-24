package com.cazadores.apics.infrastructure.exception;

public class PilarNotFoundException extends RuntimeException {
    
    public PilarNotFoundException(String message) {
        super(message);
    }
    
    public PilarNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
