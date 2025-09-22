package com.example.demo.controller;

import com.example.demo.model.request.RegisterCarRequest;
import com.example.demo.model.response.RegisterCarResponse;
import com.example.demo.model.response.RegistrationCheckResponse;
import com.example.demo.service.CarService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class RegistrationController {
    private final CarService carService;

    public RegistrationController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterCarResponse> registerCar(@RequestHeader("Authorization") String accountId,
                                                           @Valid @RequestBody RegisterCarRequest request) {
        carService.registerCar(accountId, request.registrationCode(), request.validUntil());

        return ResponseEntity.ok(RegisterCarResponse.createdSuccess());
    }

    @GetMapping("/registration/{code}")
    public ResponseEntity<RegistrationCheckResponse> checkRegistration(@PathVariable String code) {
        var response = carService.checkRegistration(code);

        return ResponseEntity.ok(response);
    }
}
