package com.deliverytracking.service;

import com.deliverytracking.entity.Driver;
import com.deliverytracking.entity.ShiftSession;
import com.deliverytracking.enums.DriverStatus;
import com.deliverytracking.repository.DriverRepository;
import com.deliverytracking.repository.ShiftSessionRepository;
import lombok.Builder;
import org.springframework.stereotype.Service;
import com.deliverytracking.enums.ShiftStatus;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShiftSessionService {

    private final ShiftSessionRepository shiftSessionRepository;
    private final DriverRepository driverRepository;

    public ShiftSessionService(
            ShiftSessionRepository shiftSessionRepository,
            DriverRepository driverRepository) {
        this.shiftSessionRepository = shiftSessionRepository;
        this.driverRepository = driverRepository;
    }

    public ShiftSession checkIn(Long driverId) {

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        ShiftSession session = new ShiftSession();

        session.setDriver(driver);
        session.setCheckInTime(LocalDateTime.now());
        session.setStatus(ShiftStatus.ACTIVE);
        driver.setStatus(DriverStatus.ON_SHIFT);
        driverRepository.save(driver);

        return shiftSessionRepository.save(session);
    }

    public ShiftSession checkOut(Long driverId) {

        ShiftSession session =
                shiftSessionRepository
                        .findTopByDriver_IdAndStatusOrderByIdDesc(
                                driverId,
                                ShiftStatus.ACTIVE
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No active shift found"));

        session.setCheckOutTime(LocalDateTime.now());
        session.setStatus(ShiftStatus.COMPLETED);
        Driver driver = session.getDriver();

        driver.setStatus(DriverStatus.OFF_SHIFT);
        driverRepository.save(driver);
        return shiftSessionRepository.save(session);
    }
    public List<ShiftSession> getDriverShifts(Long driverId) {
        return shiftSessionRepository.findTopByDriver_Id(driverId);
    }
}