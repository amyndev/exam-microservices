package com.amyndev.inventoryservice.coreapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import lombok.Getter;

@Getter
public abstract class BaseCommand<T> {
    @TargetAggregateIdentifier
    private final T id;

    public BaseCommand(T id) {
        this.id = id;
    }
}
