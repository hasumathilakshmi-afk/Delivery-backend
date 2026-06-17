package com.deliverytracking.repository;

import com.deliverytracking.entity.DeliveryOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryOrderRepository
        extends JpaRepository<DeliveryOrder, Long> {
}