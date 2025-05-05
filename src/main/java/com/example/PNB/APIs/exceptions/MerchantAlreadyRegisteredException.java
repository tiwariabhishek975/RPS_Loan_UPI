package com.example.PNB.APIs.exceptions;

public class MerchantAlreadyRegisteredException extends RuntimeException {
    public MerchantAlreadyRegisteredException(String message) {
        super(message);
    }
}