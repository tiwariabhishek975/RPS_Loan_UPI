package com.example.PNB.APIs.exceptions;

public class QrNotFoundException extends RuntimeException {
    public QrNotFoundException(String message) {
        super(message);
    }
}
