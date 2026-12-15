package com.example.GlobalExceptionHandler.exceptions;

public class DuplicateResource extends RuntimeException {
    public DuplicateResource(String message) {
        super(message);
    }
}