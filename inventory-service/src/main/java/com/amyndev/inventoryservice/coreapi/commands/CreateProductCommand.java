package com.amyndev.inventoryservice.coreapi.commands;

import lombok.Getter;

public class CreateProductCommand extends BaseCommand<String> {
    @Getter
    private final String name;
    @Getter
    private final double price;
    @Getter
    private final int quantity;

    public CreateProductCommand(String id, String name, double price, int quantity) {
        super(id);
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
