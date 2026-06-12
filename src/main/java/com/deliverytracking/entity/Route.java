package com.deliverytracking.entity;

import com.deliverytracking.enums.RouteStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "routes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String routeCode;

    private String routeName;

    private Long driverId;

    @Enumerated(EnumType.STRING)
    private RouteStatus status;
}