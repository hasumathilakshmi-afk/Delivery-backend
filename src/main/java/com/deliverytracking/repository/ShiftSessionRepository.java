package com.deliverytracking.repository;
import com.deliverytracking.enums.ShiftStatus;
import com.deliverytracking.entity.ShiftSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShiftSessionRepository
        extends JpaRepository<ShiftSession, Long> {
    Optional<ShiftSession> findTopByDriver_IdAndStatusOrderByIdDesc(
            Long driverId,
            ShiftStatus status
    );

    List<ShiftSession> findByDriver_Id(Long driverId);

    List<ShiftSession> findTopByDriver_Id(Long driverId);
}