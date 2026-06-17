package com.deliverytracking.repository;

import com.deliverytracking.entity.DriverLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DriverLocationRepository
        extends JpaRepository<DriverLocation, Long> {

    List<DriverLocation> findByDriver_Id(Long driverId);
    Optional<DriverLocation>
    findTopByDriver_IdOrderByTimestampDesc(Long driverId);
}