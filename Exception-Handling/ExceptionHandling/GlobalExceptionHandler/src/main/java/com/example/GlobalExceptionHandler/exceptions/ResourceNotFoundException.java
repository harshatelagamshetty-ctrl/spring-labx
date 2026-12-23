package com.example.GlobalExceptionHandler.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public long id;
    public String resourceName;
    public ResourceNotFoundException(long id, String resourceName) {
        super("Resource " + id + " not found");
        this.id = id;
        this.resourceName = resourceName;
    }
}
