package com.stackroute.Exception;

public class PropertyAlreadyExistsException extends Exception {

    private String message;
   // @Override
    public String getMessage() {
        return message;
    }

    public PropertyAlreadyExistsException() {

    }

    public PropertyAlreadyExistsException(String message) {
        this.message= message;
    }
}
