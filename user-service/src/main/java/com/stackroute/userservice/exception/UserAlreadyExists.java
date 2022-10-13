package com.stackroute.userservice.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class UserAlreadyExists extends Exception {

    private String message;

    public UserAlreadyExists(String message) {
        super(message);
        this.message = message;
    }
}