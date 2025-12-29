package com.amyndev.orderservice.command.controllers;

import com.amyndev.orderservice.coreapi.commands.CreateOrderCommand;
import com.amyndev.orderservice.coreapi.enums.OrderStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders/commands")
public class OrderCommandController {
    private final CommandGateway commandGateway;

    public OrderCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createOrder(@RequestBody OrderDTO orderDTO) {
        return commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                orderDTO.getCustomerId(),
                orderDTO.getProductId(),
                orderDTO.getQuantity(),
                orderDTO.getPrice()));
    }

    // DTO
    public static class OrderDTO {
        private String customerId;
        private String productId;
        private int quantity;
        private double price;

        public String getCustomerId() {
            return customerId;
        }

        public void setCustomerId(String customerId) {
            this.customerId = customerId;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }
}
