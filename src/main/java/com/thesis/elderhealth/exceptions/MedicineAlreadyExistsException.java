package com.thesis.elderhealth.exceptions;

public class MedicineAlreadyExistsException extends RuntimeException {

    public MedicineAlreadyExistsException(String message) {
        super(message);
    }
}