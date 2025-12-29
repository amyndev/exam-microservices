package com.amyndev.orderservice.coreapi.commands;

import lombok.Getter;

public class CreateOrderCommand extends BaseCommand<String> {
    @Getter
    private final String customerId;
    @Getter
    private final String productId;
    @Getter
    private final int quantity;
    @Getter
    private final double price;

    public CreateOrderCommand(String id, String customerId, String productId, int quantity, double price) {
        super(id);
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }
}
