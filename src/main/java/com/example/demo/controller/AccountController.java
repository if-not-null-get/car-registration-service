package com.example.demo.controller;

import com.example.demo.model.Account;
import com.example.demo.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/account")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, String> body) {
        String accountId = body.get("accountId");
        Account acc = service.createAccount(accountId);
        if (acc == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "description", "Proslijeđeni account ID već postoji ili je neispravan."
            ));
        }
        return ResponseEntity.ok(Map.of(
                "success", true,
                "description", "Vaš račun je uspješno otvoren",
                "password", acc.getPassword()
        ));
    }
}
