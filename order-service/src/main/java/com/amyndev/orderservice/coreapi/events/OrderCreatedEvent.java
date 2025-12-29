package com.amyndev.orderservice.coreapi.events;

import com.amyndev.orderservice.coreapi.enums.OrderStatus;
import lombok.Getter;

public class OrderCreatedEvent extends BaseEvent<String> {
    @Getter
    private final String customerId;
    @Getter
    private final String productId;
    @Getter
    private final int quantity;
    @Getter
    private final double price;
    @Getter
    private final OrderStatus status;

    public OrderCreatedEvent(String id, String customerId, String productId, int quantity, double price,
            OrderStatus status) {
        super(id);
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }
}
