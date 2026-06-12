package com.deliverytracking.repository;

import java.util.Optional;
import com.deliverytracking.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByEmployeeId(String employeeId);
}