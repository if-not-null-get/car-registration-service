package com.example.demo.model.response;

public record RegisterCarResponse(boolean success, String description) {

    public static RegisterCarResponse createdSuccess() {
        return new RegisterCarResponse(true, "The car is registered successfully");
    }

    public static RegisterCarResponse carAlreadyExists() {
        return new RegisterCarResponse(false, "Provided car is already registered");
    }

    public static RegisterCarResponse validationError(String message) {
        return new RegisterCarResponse(false, message);
    }
}
