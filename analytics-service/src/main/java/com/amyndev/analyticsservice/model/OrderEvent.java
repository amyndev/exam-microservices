package com.amyndev.analyticsservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private String id;
    private String customerId;
    private String productId;
    private int quantity;
    private double price;
    private String status;
}
