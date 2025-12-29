package com.amyndev.orderservice.command.aggregates;

import com.amyndev.orderservice.coreapi.commands.CreateOrderCommand;
import com.amyndev.orderservice.coreapi.commands.UpdateOrderStatusCommand;
import com.amyndev.orderservice.coreapi.enums.OrderStatus;
import com.amyndev.orderservice.coreapi.events.OrderCreatedEvent;
import com.amyndev.orderservice.coreapi.events.OrderStatusUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String id;
    private String customerId;
    private String productId;
    private int quantity;
    private double price;
    private OrderStatus status;

    public OrderAggregate() {
        // Required by Axon
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        apply(new OrderCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                command.getProductId(),
                command.getQuantity(),
                command.getPrice(),
                OrderStatus.CREATED));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.id = event.getId();
        this.customerId = event.getCustomerId();
        this.productId = event.getProductId();
        this.quantity = event.getQuantity();
        this.price = event.getPrice();
        this.status = event.getStatus();
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {
        apply(new OrderStatusUpdatedEvent(command.getId(), command.getStatus()));
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }
}
