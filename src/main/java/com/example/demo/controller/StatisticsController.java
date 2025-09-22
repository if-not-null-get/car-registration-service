package com.example.demo.controller;

import com.example.demo.repo.AccountRepository;
import com.example.demo.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class StatisticsController {
    private final CarService service;
    private final AccountRepository accountRepo;

    public StatisticsController(CarService service, AccountRepository accountRepo) {
        this.service = service;
        this.accountRepo = accountRepo;
    }

    @GetMapping("/statistics/{accountId}")
    public ResponseEntity<?> stats(@RequestHeader("Authorization") String auth,
                                   @PathVariable String accountId) {
        if (auth == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized - missing Authorization header"));
        }

        if (!accountRepo.existsById(auth)) {
            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized - account not found"));
        }

        if (!accountRepo.existsById(accountId)) {
            return ResponseEntity.status(404).body(Map.of("error", "Account not found"));
        }

        long count = service.getCarCountForAccount(accountId);

        return ResponseEntity.ok(Map.of(accountId, count));
    }
}
