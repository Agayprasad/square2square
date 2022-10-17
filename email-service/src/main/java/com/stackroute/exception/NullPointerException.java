package com.stackroute.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.OK,reason="Required details are missing")
public class NullPointerException extends Exception{

    private static final long serialVersionUID = 1L;


    public NullPointerException(String message) {
        super(message);
    }


}