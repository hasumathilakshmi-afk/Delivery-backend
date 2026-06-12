package com.deliverytracking.entity;

import com.deliverytracking.enums.FailureReason;
import com.deliverytracking.enums.StopStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stops")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long routeId;

    private String customerName;

    private String address;

    @Enumerated(EnumType.STRING)
    private StopStatus status;

    @Enumerated(EnumType.STRING)
    private FailureReason failureReason;
}