package org.example.exception;

public class DnaAlreadyExistsException extends RuntimeException {
    public DnaAlreadyExistsException(String message) {
        super(message);
    }
}
