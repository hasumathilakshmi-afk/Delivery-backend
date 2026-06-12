package com.deliverytracking.repository;

import com.deliverytracking.entity.ShiftSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ShiftSessionRepository
        extends JpaRepository<ShiftSession, Long> {
    Optional<ShiftSession> findTopByDriverIdAndStatusOrderByIdDesc(
            Long driverId,
            String status
    );
}