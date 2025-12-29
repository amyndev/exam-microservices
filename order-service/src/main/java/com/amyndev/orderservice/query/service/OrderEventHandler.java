package com.amyndev.orderservice.query.service;

import com.amyndev.orderservice.coreapi.events.OrderCreatedEvent;
import com.amyndev.orderservice.coreapi.events.OrderStatusUpdatedEvent;
import com.amyndev.orderservice.query.entities.Order;
import com.amyndev.orderservice.query.repositories.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.cloud.stream.function.StreamBridge;

@Service
public class OrderEventHandler {
    private final OrderRepository orderRepository;
    private final StreamBridge streamBridge;

    public OrderEventHandler(OrderRepository orderRepository, StreamBridge streamBridge) {
        this.orderRepository = orderRepository;
        this.streamBridge = streamBridge;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {
        Order order = new Order();
        order.setId(event.getId());
        order.setCustomerId(event.getCustomerId());
        order.setProductId(event.getProductId());
        order.setQuantity(event.getQuantity());
        order.setPrice(event.getPrice());
        order.setStatus(event.getStatus());
        orderRepository.save(order);

        // Publish to Kafka
        streamBridge.send("order-out-0", event);
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        Order order = orderRepository.findById(event.getId()).orElse(null);
        if (order != null) {
            order.setStatus(event.getStatus());
            orderRepository.save(order);
        }
    }
}
