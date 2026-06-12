package com.deliverytracking.service;
import com.deliverytracking.repository.ShiftSessionRepository;
import com.deliverytracking.entity.Driver;
import com.deliverytracking.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.deliverytracking.entity.ShiftSession;
import com.deliverytracking.enums.DriverStatus;
import java.time.LocalDateTime;
import java.util.List;
import com.deliverytracking.entity.Driver;
import com.deliverytracking.repository.DriverRepository;
import com.deliverytracking.repository.ShiftSessionRepository;


@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;
    private final ShiftSessionRepository shiftSessionRepository;
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver saveDriver(Driver driver) {
        return driverRepository.save(driver);
    }
    public String checkIn(String employeeId) {

        Driver driver = driverRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        driver.setStatus(DriverStatus.ON_SHIFT);

        driverRepository.save(driver);

        ShiftSession session = ShiftSession.builder()
                .driverId(driver.getId())
                .checkInTime(LocalDateTime.now())
                .status("ACTIVE")
                .build();

        shiftSessionRepository.save(session);

        return "Check-in successful";
    }

    public String checkOut(String employeeId) {

        Driver driver = driverRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        ShiftSession session = shiftSessionRepository
                .findTopByDriverIdAndStatusOrderByIdDesc(
                        driver.getId(),
                        "ACTIVE")
                .orElseThrow(() ->
                        new RuntimeException("No active shift found"));

        session.setCheckOutTime(LocalDateTime.now());
        session.setStatus("COMPLETED");

        shiftSessionRepository.save(session);

        driver.setStatus(DriverStatus.OFF_SHIFT);
        driverRepository.save(driver);

        return "Check-out successful";
    }
    public DriverStatus getDriverStatus(String employeeId) {

        Driver driver = driverRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        return driver.getStatus();
    }

}