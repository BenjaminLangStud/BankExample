package com.example.multithreading.exceptions;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException() {
        super();
    }
    public InsufficientFundsException(String message) {
        super(message);
    }
}
