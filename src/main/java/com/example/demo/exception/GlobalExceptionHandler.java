package com.example.demo.exception;

import com.example.demo.model.response.AccountResponse;
import com.example.demo.model.response.RegisterCarResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateAccountException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public AccountResponse handleDuplicateAccount(DuplicateAccountException ex) {
        return AccountResponse.accountAlreadyExists();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public AccountResponse handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().getFirst().getDefaultMessage();

        return AccountResponse.validationError(message);
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public RegisterCarResponse handleUnauthorized(UnauthorizedException ex) {
        return RegisterCarResponse.validationError("Unauthorized - " + ex.getMessage());
    }

    @ExceptionHandler(CarAlreadyRegisteredException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public RegisterCarResponse handleCarAlreadyRegistered(CarAlreadyRegisteredException ex) {
        return RegisterCarResponse.carAlreadyExists();
    }

    @ExceptionHandler(RegistrationNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleRegistrationNotFound(RegistrationNotFoundException ex) {
        return Map.of("message", "Registration not found");
    }
}
