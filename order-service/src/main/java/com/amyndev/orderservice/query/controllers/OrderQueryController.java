package com.amyndev.orderservice.query.controllers;

import com.amyndev.orderservice.coreapi.queries.FindAllOrdersQuery;
import com.amyndev.orderservice.query.entities.Order;
import com.amyndev.orderservice.query.repositories.OrderRepository;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders/query")
public class OrderQueryController {
    private final QueryGateway queryGateway;
    private final OrderRepository orderRepository;

    public OrderQueryController(QueryGateway queryGateway, OrderRepository orderRepository) {
        this.queryGateway = queryGateway;
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public CompletableFuture<List<Order>> getAllOrders() {
        return queryGateway.query(new FindAllOrdersQuery(), ResponseTypes.multipleInstancesOf(Order.class));
    }

    @QueryHandler
    public List<Order> handle(FindAllOrdersQuery query) {
        return orderRepository.findAll();
    }
}
