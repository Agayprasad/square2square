package com.stackroute.userservice.exception;

public class InvalidCredentialsException extends Exception {
    private String message;

    public InvalidCredentialsException(String message) {
        super(message);
        this.message = message;
    }
}
