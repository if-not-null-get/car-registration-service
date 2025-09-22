package com.example.demo.controller;

import com.example.demo.model.request.CreateAccountRequest;
import com.example.demo.model.response.AccountResponse;
import com.example.demo.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
        var acc = service.createAccount(request.accountId());

        return ResponseEntity.ok(AccountResponse.success(acc.getPassword()));
    }
}
