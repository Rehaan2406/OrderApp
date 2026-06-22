package com.rehaan.OrderApp.exception;

public class DriverUnavailableException
        extends RuntimeException {

    public DriverUnavailableException(
            String message) {

        super(message);
    }
}