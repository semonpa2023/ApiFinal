package com.cazadores.apics.infrastructure.exception;

public class MensajeNotFoundException extends RuntimeException {
    
    public MensajeNotFoundException(String message) {
        super(message);
    }
    
    public MensajeNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
