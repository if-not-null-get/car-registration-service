package com.example.demo.service;

import com.example.demo.exception.DuplicateAccountException;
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
        if (repo.existsById(accountId)) {
            throw new DuplicateAccountException("Account ID already exists!");
        }

        var acc = new Account();
        acc.setAccountId(accountId);
        acc.setPassword(generatePassword());

        return repo.save(acc);
    }

    private String generatePassword() {
        return PasswordGenerator.generatePassword(8);
    }
}
