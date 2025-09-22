package com.example.demo.exception;

public class CarAlreadyRegisteredException extends RuntimeException {
    public CarAlreadyRegisteredException(String message) {
        super(message);
    }
}
