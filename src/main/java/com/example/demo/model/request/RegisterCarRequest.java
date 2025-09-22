package com.example.demo.model.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RegisterCarRequest(
        @NotBlank(message = "Registration code cannot be empty")
        String registrationCode,

        @NotNull(message = "Valid until is required")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate validUntil
) {}
