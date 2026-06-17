package com.deliverytracking.controller;
import com.deliverytracking.dto.DriverCheckInRequest;
import com.deliverytracking.entity.Driver;
import com.deliverytracking.service.DriverService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.deliverytracking.dto.DriverCheckOutRequest;
import com.deliverytracking.enums.DriverStatus;
import java.util.List;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @PostMapping
    public Driver createDriver(@Valid @RequestBody Driver driver) {
        return driverService.saveDriver(driver);
    }
    @PostMapping( "/check-in")
    public String checkIn(
            @RequestBody DriverCheckInRequest request) {

        return driverService.checkIn(
                request.getEmployeeId());
    }
    @PostMapping("/check-out")
    public String checkOut(
            @RequestBody DriverCheckOutRequest request) {

        return driverService.checkOut(
                request.getEmployeeId());
    }
    @GetMapping("/status/{employeeId}")
    public DriverStatus getStatus(
            @PathVariable String employeeId) {

        return driverService.getDriverStatus(employeeId);
    }@GetMapping("/{id}")
    public Driver getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }
}