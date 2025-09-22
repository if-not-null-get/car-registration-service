package com.example.demo.model.response;

public record AccountResponse(boolean success, String description, String password) {
    public static AccountResponse success(String password) {
        return new AccountResponse(true, "Your account created successfully", password);
    }

    public static AccountResponse accountAlreadyExists() {
        return new AccountResponse(false, "Provided AccountId already exists or is incorrect", null);
    }

    public static AccountResponse validationError(String message) {
        return new AccountResponse(false, message, null);
    }
}

