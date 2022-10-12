package com.stackroute.Exception;

public class PropertyNotFoundException extends Throwable {
    private String message;

    // @Override
    public String getMessage() {
        return message;
    }

    public PropertyNotFoundException() {
    }

    public PropertyNotFoundException(String message) {
        this.message = message;
    }
}
