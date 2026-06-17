package com.deliverytracking.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    private String orderNumber;
    private String customerName;
    private String pickupAddress;
    private String deliveryAddress;
}