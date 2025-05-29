package com.Leadservices.API.exceptions;

public class MerchantAlreadyRegisteredException extends RuntimeException {
    public MerchantAlreadyRegisteredException(String message) {
        super(message);
    }
}