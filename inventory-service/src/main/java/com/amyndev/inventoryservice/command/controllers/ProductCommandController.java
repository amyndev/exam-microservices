package com.amyndev.inventoryservice.command.controllers;

import com.amyndev.inventoryservice.coreapi.commands.CreateProductCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/products/commands")
public class ProductCommandController {
    private final CommandGateway commandGateway;

    public ProductCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createProduct(@RequestBody ProductDTO productDTO) {
        return commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                productDTO.getName(),
                productDTO.getPrice(),
                productDTO.getQuantity()));
    }

    // DTO Inner Class
    public static class ProductDTO {
        private String name;
        private double price;
        private int quantity;

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }
}
