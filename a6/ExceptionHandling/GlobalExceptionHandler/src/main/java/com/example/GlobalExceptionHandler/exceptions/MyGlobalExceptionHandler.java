package com.example.GlobalExceptionHandler.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyGlobalExceptionHandler {

    @ExceptionHandler(DuplicateResource.class)
    public ResponseEntity<String>duplicateResource(DuplicateResource e) {
        String message = e.getMessage();
        return new ResponseEntity<>(message, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String>resourceNotFound(ResourceNotFoundException e) {
        String message = e.getMessage();
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AuctionClosedException.class)
    public ResponseEntity<String>auctionClosed(AuctionClosedException e) {
        String message=e.getMessage();
        return new ResponseEntity<>(message,HttpStatus.REQUEST_TIMEOUT);
    }

}
