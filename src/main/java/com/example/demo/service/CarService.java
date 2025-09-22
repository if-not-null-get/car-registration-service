package com.example.demo.service;

import com.example.demo.exception.CarAlreadyRegisteredException;
import com.example.demo.exception.RegistrationNotFoundException;
import com.example.demo.exception.UnauthorizedException;
import com.example.demo.model.Car;
import com.example.demo.model.response.RegistrationCheckResponse;
import com.example.demo.repo.AccountRepository;
import com.example.demo.repo.CarRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CarService {
    private final CarRepository carRepository;
    private final AccountRepository accountRepository;

    public CarService(CarRepository carRepository, AccountRepository accountRepository) {
        this.carRepository = carRepository;
        this.accountRepository = accountRepository;
    }

    public Car registerCar(String accountId, String regCode, LocalDate until) {
        var acc = accountRepository.findById(accountId)
                .orElseThrow(() -> new UnauthorizedException("Account not found"));

        if (carRepository.existsByRegistrationCode(regCode)) {
            throw new CarAlreadyRegisteredException("Car already registered");
        }

        var car = new Car();
        car.setAccount(acc);
        car.setRegistrationCode(regCode);
        car.setValidUntil(until);

        return carRepository.save(car);
    }

    public RegistrationCheckResponse checkRegistration(String code) {
        var car = carRepository.findByRegistrationCode(code)
                .orElseThrow(() -> new RegistrationNotFoundException("Registration not found"));

        boolean isValid = car.getValidUntil().isAfter(LocalDate.now());

        return isValid
                ? RegistrationCheckResponse.valid(car.getValidUntil())
                : RegistrationCheckResponse.expired(car.getValidUntil());
    }

    public long getCarCountForAccount(String accountId) {
        return carRepository.countByAccount_AccountId(accountId);
    }

    public List<Car> allCars() {
        return carRepository.findAll();
    }
}
