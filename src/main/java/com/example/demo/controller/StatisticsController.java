package com.example.demo.controller;

import com.example.demo.model.Car;
import com.example.demo.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class StatisticsController {
    private final CarService service;

    public StatisticsController(CarService service) {
        this.service = service;
    }

    @GetMapping("/statistics/{accountId}")
    public ResponseEntity<?> stats(@RequestHeader(value = "Authorization", required = false) String accountIdHeader,
                                   @PathVariable String accountId) {
        // we don't strictly enforce header == path here; header may be used for auth
        Map<String, Long> map = service.allCars().stream()
                .collect(Collectors.groupingBy(car -> car.getAccount().getAccountId(), Collectors.counting()));
        return ResponseEntity.ok(map);
    }
}
