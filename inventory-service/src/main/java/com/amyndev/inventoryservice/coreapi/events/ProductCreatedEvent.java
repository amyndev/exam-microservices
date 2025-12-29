package com.amyndev.inventoryservice.coreapi.events;

import lombok.Getter;

public class ProductCreatedEvent extends BaseEvent<String> {
    @Getter
    private final String name;
    @Getter
    private final double price;
    @Getter
    private final int quantity;

    public ProductCreatedEvent(String id, String name, double price, int quantity) {
        super(id);
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
