package com.sunbeam.crm.exception;

public class InvalidEmployeeStateException extends RuntimeException {
    public InvalidEmployeeStateException(String message) {
        super(message);
    }
}
