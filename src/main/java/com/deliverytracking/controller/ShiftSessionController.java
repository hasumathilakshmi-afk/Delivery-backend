package com.deliverytracking.controller;

import com.deliverytracking.entity.ShiftSession;
import com.deliverytracking.service.ShiftSessionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shifts")
public class ShiftSessionController {

    private final ShiftSessionService shiftSessionService;

    public ShiftSessionController(
            ShiftSessionService shiftSessionService) {
        this.shiftSessionService = shiftSessionService;
    }

    @PostMapping("/checkin/{driverId}")
    public ShiftSession checkIn(
            @PathVariable Long driverId) {

        return shiftSessionService.checkIn(driverId);
    }

    @PostMapping("/checkout/{driverId}")
    public ShiftSession checkOut(
            @PathVariable Long driverId) {

        return shiftSessionService.checkOut(driverId);
    }
    @GetMapping("/driver/{driverId}")
    public List<ShiftSession> getDriverShifts(
            @PathVariable Long driverId) {

        return shiftSessionService.getDriverShifts(driverId);
    }
}