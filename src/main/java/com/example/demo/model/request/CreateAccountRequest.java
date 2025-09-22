package com.example.demo.model.request;

import jakarta.validation.constraints.NotBlank;

public record CreateAccountRequest(@NotBlank(message = "Account ID cannot be empty!") String accountId) {}
