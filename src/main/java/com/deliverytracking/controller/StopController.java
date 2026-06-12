package com.deliverytracking.controller;

import com.deliverytracking.entity.Stop;
import com.deliverytracking.service.StopService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.deliverytracking.enums.FailureReason;

import java.util.List;

@RestController
@RequestMapping("/stops")
@RequiredArgsConstructor
public class StopController {

    private final StopService stopService;

    @PostMapping
    public Stop createStop(
            @RequestBody Stop stop) {

        return stopService.createStop(stop);
    }

    @GetMapping("/route/{routeId}")
    public List<Stop> getStops(
            @PathVariable Long routeId) {

        return stopService.getStopsByRoute(routeId);
    }
    @PutMapping("/{id}/delivered")
    public Stop markDelivered(
            @PathVariable Long id) {

        return stopService.markDelivered(id);
    }
    @PutMapping("/{id}/failed")
    public Stop markFailed(
            @PathVariable Long id,
            @RequestParam FailureReason reason) {

        return stopService.markFailed(id, reason);
    }
}