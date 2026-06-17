package com.deliverytracking.service;
import com.deliverytracking.enums.ShiftStatus;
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
import com.deliverytracking.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;
    private final ShiftSessionRepository shiftSessionRepository;
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));
    }
    public Driver saveDriver(Driver driver) {
        return driverRepository.save(driver);
    }
    public String checkIn(String employeeId) {

        Driver driver = driverRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Driver not found"));
        driver.setStatus(DriverStatus.ON_SHIFT);

        driverRepository.save(driver);

        ShiftSession session = ShiftSession.builder()
                .driver(driver)
                .checkInTime(LocalDateTime.now())
                .status(ShiftStatus.ACTIVE)
                .build();

        shiftSessionRepository.save(session);

        return "Check-in successful";
    }

    public String checkOut(String employeeId) {

        Driver driver = driverRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Driver not found"));

        ShiftSession session = shiftSessionRepository
                .findTopByDriver_IdAndStatusOrderByIdDesc(
                        driver.getId(),
                        ShiftStatus.ACTIVE)
                .orElseThrow(() ->
                        new ResourceNotFoundException("No Active Shift Found"));

        session.setCheckOutTime(LocalDateTime.now());
        session.setStatus(ShiftStatus.COMPLETED);

        shiftSessionRepository.save(session);

        driver.setStatus(DriverStatus.OFF_SHIFT);
        driverRepository.save(driver);

        return "Check-out successful";
    }
    public DriverStatus getDriverStatus(String employeeId) {

        Driver driver = driverRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Driver not found"));

        return driver.getStatus();
    }

}