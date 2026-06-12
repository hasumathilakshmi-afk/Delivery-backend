package com.deliverytracking.repository;

import com.deliverytracking.entity.Stop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StopRepository
        extends JpaRepository<Stop, Long> {

    List<Stop> findByRouteId(Long routeId);
}