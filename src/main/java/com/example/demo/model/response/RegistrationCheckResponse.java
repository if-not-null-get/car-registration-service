package com.example.demo.model.response;

import java.time.LocalDate;

public record RegistrationCheckResponse(boolean valid, String validUntil, String message) {

    public static RegistrationCheckResponse valid(LocalDate validUntil) {
        return new RegistrationCheckResponse(true, validUntil.toString(), "Your registration is valid");
    }

    public static RegistrationCheckResponse expired(LocalDate validUntil) {
        return new RegistrationCheckResponse(false, validUntil.toString(), "Your registration is expired.");
    }
}
