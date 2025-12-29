package com.amyndev.orderservice.query.entities;

import com.amyndev.orderservice.coreapi.enums.OrderStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    private String id;
    private String customerId;
    private String productId;
    private int quantity;
    private double price;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
