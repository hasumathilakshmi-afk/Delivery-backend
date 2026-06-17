package com.deliverytracking.controller;
import com.deliverytracking.service.DriverLocationService;
import com.deliverytracking.service.DriverLocationService;
import com.deliverytracking.dto.LocationUpdateRequest;
import com.deliverytracking.entity.DriverLocation;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/locations")
public class LocationController {

    private final DriverLocationService locationService;

    public LocationController(
            DriverLocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/update")
    public DriverLocation updateLocation(
            @RequestBody LocationUpdateRequest request) {

        return locationService.updateLocation(
                request.getDriverId(),
                request.getLatitude(),
                request.getLongitude()
        );
    }
    @GetMapping("/driver/{driverId}")
    public DriverLocation getLatestLocation(
            @PathVariable Long driverId) {

        return locationService
                .getLatestLocation(driverId);
    }
}