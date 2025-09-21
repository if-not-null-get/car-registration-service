package com.example.demo.service;

import com.example.demo.model.Account;
import com.example.demo.model.Car;
import com.example.demo.repo.CarRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CarService {
    private final CarRepository repo;

    public CarService(CarRepository repo) {
        this.repo = repo;
    }

    public Car registerCar(Account acc, String regCode, LocalDate until) {
        if (acc == null || regCode == null || regCode.isBlank() || until == null) return null;
        if (repo.existsByRegistrationCode(regCode)) return null;
        Car car = new Car();
        car.setAccount(acc);
        car.setRegistrationCode(regCode);
        car.setValidUntil(until);
        return repo.save(car);
    }

    public Car findByCode(String code) {
        return repo.findByRegistrationCode(code).orElse(null);
    }

    public List<Car> allCars() {
        return repo.findAll();
    }
}
