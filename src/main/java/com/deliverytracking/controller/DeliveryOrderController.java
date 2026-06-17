package com.deliverytracking.controller;

import com.deliverytracking.entity.DeliveryOrder;
import com.deliverytracking.enums.OrderStatus;
import com.deliverytracking.service.DeliveryOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class DeliveryOrderController {

    private final DeliveryOrderService orderService;

    @PostMapping
    public DeliveryOrder createOrder(
            @RequestBody DeliveryOrder order) {

        return orderService.createOrder(order);
    }

    @GetMapping
    public List<DeliveryOrder> getAllOrders() {

        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public DeliveryOrder getOrder(
            @PathVariable Long id) {

        return orderService.getOrder(id);
    }

    @PostMapping("/{orderId}/assign/{driverId}")
    public DeliveryOrder assignDriver(
            @PathVariable Long orderId,
            @PathVariable Long driverId) {

        return orderService.assignDriver(
                orderId,
                driverId);
    }

    @PutMapping("/{orderId}/status")
    public DeliveryOrder updateStatus(
            @PathVariable Long orderId,
            @RequestParam OrderStatus status) {

        return orderService.updateStatus(
                orderId,
                status);
    }
}