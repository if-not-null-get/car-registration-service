package com.example.demo.controller;

import com.example.demo.model.Account;
import com.example.demo.model.Car;
import com.example.demo.repo.AccountRepository;
import com.example.demo.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
public class RegistrationController {
    private final CarService carService;
    private final AccountRepository accRepo;

    public RegistrationController(CarService carService, AccountRepository accRepo) {
        this.carService = carService;
        this.accRepo = accRepo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerCar(@RequestHeader(value = "Authorization", required = false) String accountId,
                                         @RequestBody Map<String, String> body) {
        if (accountId == null) {
            return ResponseEntity.status(401).body(Map.of("success", false, "description", "Unauthorized - missing Authorization header"));
        }

        Account acc = accRepo.findById(accountId).orElse(null);
        if (acc == null) {
            return ResponseEntity.status(401).body(Map.of("success", false, "description", "Unauthorized - account not found"));
        }

        String regCode = body.get("registrationCode");
        String until = body.get("validUntil");
        LocalDate valid;

        try {
            valid = LocalDate.parse(until);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "description", "Invalid date format. Use YYYY-MM-DD"));
        }

        Car car = carService.registerCar(acc, regCode, valid);

        if (car == null) {
            return ResponseEntity.badRequest().body(Map.of("success", false,
                    "description", "Proslijeđeni automobil je već registrovan ili su podaci neispravni."));
        }

        return ResponseEntity.ok(Map.of("success", true, "description", "Automobil je uspješno registrovan."));
    }

    @GetMapping("/registration/{code}")
    public ResponseEntity<?> check(@PathVariable String code) {
        Car car = carService.findByCode(code);
        if (car == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Registracija nije pronađena"));
        }

        boolean isValid = car.getValidUntil().isAfter(LocalDate.now());
        String msg = isValid ? "Vaša registracija je validna" : "Vaša registracija je istekla.";

        return ResponseEntity.ok(Map.of(
                "valid", isValid,
                "validUntil", car.getValidUntil().toString(),
                "message", msg
        ));
    }
}
