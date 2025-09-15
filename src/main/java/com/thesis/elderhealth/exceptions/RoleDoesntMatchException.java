package com.thesis.elderhealth.exceptions;

public class RoleDoesntMatchException extends RuntimeException{

    public RoleDoesntMatchException(String message) {
        super(message);
    }
}
