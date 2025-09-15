package com.thesis.elderhealth.exceptions;

public class LoginMismatchException extends RuntimeException{

    public LoginMismatchException(String message) {
        super(message);
    }
}
