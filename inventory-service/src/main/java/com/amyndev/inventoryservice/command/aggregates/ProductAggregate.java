package com.amyndev.inventoryservice.command.aggregates;

import com.amyndev.inventoryservice.coreapi.commands.CreateProductCommand;
import com.amyndev.inventoryservice.coreapi.commands.UpdateProductCommand;
import com.amyndev.inventoryservice.coreapi.events.ProductCreatedEvent;
import com.amyndev.inventoryservice.coreapi.events.ProductUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class ProductAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private double price;
    private int quantity;

    public ProductAggregate() {
        // Required by Axon
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        // Validation logic here if needed
        apply(new ProductCreatedEvent(command.getId(), command.getName(), command.getPrice(), command.getQuantity()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
    }

    @CommandHandler
    public void handle(UpdateProductCommand command) {
        apply(new ProductUpdatedEvent(command.getId(), command.getName(), command.getPrice(), command.getQuantity()));
    }

    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
    }
}
