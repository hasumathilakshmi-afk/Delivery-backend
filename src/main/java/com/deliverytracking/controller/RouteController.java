package com.deliverytracking.controller;

import com.deliverytracking.entity.Route;
import com.deliverytracking.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @PostMapping
    public Route createRoute(
            @RequestBody Route route) {

        return routeService.createRoute(route);
    }

    @GetMapping
    public List<Route> getAllRoutes() {

        return routeService.getAllRoutes();
    }

    @GetMapping("/{id}")
    public Route getRoute(
            @PathVariable Long id) {

        return routeService.getRoute(id);
    }
    @PostMapping("/{routeId}/assign/{driverId}")
    public Route assignRoute(
            @PathVariable Long routeId,
            @PathVariable Long driverId) {

        return routeService.assignRoute(
                routeId,
                driverId);
    }
}