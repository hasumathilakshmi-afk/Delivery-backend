package com.deliverytracking.entity;

import jakarta.persistence.*;
import lombok.*;
import com.deliverytracking.enums.ShiftStatus;
import java.time.LocalDateTime;

@Entity
@Table(name = "shift_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShiftSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;
    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

    @Enumerated(EnumType.STRING)
    private ShiftStatus status;
}