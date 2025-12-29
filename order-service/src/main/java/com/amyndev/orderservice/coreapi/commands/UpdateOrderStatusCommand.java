package com.amyndev.orderservice.coreapi.commands;

import com.amyndev.orderservice.coreapi.enums.OrderStatus;
import lombok.Getter;

public class UpdateOrderStatusCommand extends BaseCommand<String> {
    @Getter
    private final OrderStatus status;

    public UpdateOrderStatusCommand(String id, OrderStatus status) {
        super(id);
        this.status = status;
    }
}
