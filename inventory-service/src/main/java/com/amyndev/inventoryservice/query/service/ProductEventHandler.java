package com.amyndev.inventoryservice.query.service;

import com.amyndev.inventoryservice.coreapi.events.ProductCreatedEvent;
import com.amyndev.inventoryservice.coreapi.events.ProductUpdatedEvent;
import com.amyndev.inventoryservice.query.entities.Product;
import com.amyndev.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
public class ProductEventHandler {
    private final ProductRepository productRepository;

    public ProductEventHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Product product = new Product();
        product.setId(event.getId());
        product.setName(event.getName());
        product.setPrice(event.getPrice());
        product.setQuantity(event.getQuantity());
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {
        Product product = productRepository.findById(event.getId()).orElse(null);
        if (product != null) {
            product.setName(event.getName());
            product.setPrice(event.getPrice());
            product.setQuantity(event.getQuantity());
            productRepository.save(product);
        }
    }
}
