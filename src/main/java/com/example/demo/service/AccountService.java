package com.example.demo.service;

import com.example.demo.model.Account;
import com.example.demo.repo.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(String accountId) {
        if (accountId == null || accountId.isBlank()) return null;

        if (repo.existsById(accountId)) return null;

        Account acc = new Account();
        acc.setAccountId(accountId);
        acc.setPassword(generatePassword());

        return repo.save(acc);
    }

    public Account findById(String accountId) {
        return repo.findById(accountId).orElse(null);
    }

    private String generatePassword() {
        return PasswordGenerator.generatePassword(8);
    }
}
