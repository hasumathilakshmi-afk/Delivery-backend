package com.deliverytracking.service;

import com.deliverytracking.entity.Driver;
import com.deliverytracking.entity.DriverLocation;
import com.deliverytracking.repository.DriverLocationRepository;
import com.deliverytracking.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DriverLocationService {

    private final DriverLocationRepository driverLocationRepository;
    private final DriverRepository driverRepository;

    public DriverLocationService(
            DriverLocationRepository driverLocationRepository,
            DriverRepository driverRepository) {

        this.driverLocationRepository = driverLocationRepository;
        this.driverRepository = driverRepository;
    }

    public DriverLocation updateLocation(
            Long driverId,
            Double latitude,
            Double longitude) {

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        DriverLocation location = DriverLocation.builder()
                .driver(driver)
                .latitude(latitude)
                .longitude(longitude)
                .timestamp(LocalDateTime.now())
                .build();

        return driverLocationRepository.save(location);
    }

    public List<DriverLocation> getDriverLocations(
            Long driverId) {

        return driverLocationRepository
                .findByDriver_Id(driverId);
    }
    public DriverLocation getLatestLocation(Long driverId) {

        return driverLocationRepository
                .findTopByDriver_IdOrderByTimestampDesc(driverId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Location not found"));
    }
}