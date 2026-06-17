package com.deliverytracking.service;

import com.deliverytracking.entity.DeliveryOrder;
import com.deliverytracking.entity.Driver;
import com.deliverytracking.enums.OrderStatus;
import com.deliverytracking.exception.ResourceNotFoundException;
import com.deliverytracking.repository.DeliveryOrderRepository;
import com.deliverytracking.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryOrderService {

    private final DeliveryOrderRepository orderRepository;
    private final DriverRepository driverRepository;

    public DeliveryOrder createOrder(DeliveryOrder order) {

        order.setStatus(OrderStatus.CREATED);

        return orderRepository.save(order);
    }

    public List<DeliveryOrder> getAllOrders() {

        return orderRepository.findAll();
    }

    public DeliveryOrder getOrder(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));
    }

    public DeliveryOrder assignDriver(
            Long orderId,
            Long driverId) {

        DeliveryOrder order =
                orderRepository.findById(orderId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Order not found"));

        Driver driver =
                driverRepository.findById(driverId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Driver not found"));

        order.setDriver(driver);
        order.setStatus(OrderStatus.ASSIGNED);

        return orderRepository.save(order);
    }

    public DeliveryOrder updateStatus(
            Long orderId,
            OrderStatus status) {

        DeliveryOrder order =
                orderRepository.findById(orderId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Order not found"));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}