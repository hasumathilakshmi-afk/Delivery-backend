package com.deliverytracking.service;

import com.deliverytracking.entity.Route;
import com.deliverytracking.enums.RouteStatus;
import com.deliverytracking.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.deliverytracking.entity.Driver;
import com.deliverytracking.repository.DriverRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteService {

    private final RouteRepository routeRepository;
    private final DriverRepository driverRepository;
    public Route createRoute(Route route) {

        route.setStatus(RouteStatus.CREATED);

        return routeRepository.save(route);
    }

    public List<Route> getAllRoutes() {

        return routeRepository.findAll();
    }

    public Route getRoute(Long id) {

        return routeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Route not found"));
    }
    public Route assignRoute(Long routeId, Long driverId) {

        Route route = routeRepository.findById(routeId)
                .orElseThrow(() ->
                        new RuntimeException("Route not found"));

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        route.setDriverId(driver.getId());
        route.setStatus(RouteStatus.ASSIGNED);

        return routeRepository.save(route);
    }
}