package com.amyndev.orderservice.coreapi.events;

import com.amyndev.orderservice.coreapi.enums.OrderStatus;
import lombok.Getter;

public class OrderStatusUpdatedEvent extends BaseEvent<String> {
    @Getter
    private final OrderStatus status;

    public OrderStatusUpdatedEvent(String id, OrderStatus status) {
        super(id);
        this.status = status;
    }
}
