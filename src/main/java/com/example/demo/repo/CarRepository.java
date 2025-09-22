package com.example.demo.repo;

import com.example.demo.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarRepository extends JpaRepository<Car, Long> {
    Optional<Car> findByRegistrationCode(String registrationCode);
    boolean existsByRegistrationCode(String registrationCode);
    long countByAccount_AccountId(String accountId);
}
