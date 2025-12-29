package com.amyndev.inventoryservice.query.controllers;

import com.amyndev.inventoryservice.coreapi.queries.FindAllProductsQuery;
import com.amyndev.inventoryservice.query.entities.Product;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.amyndev.inventoryservice.query.repositories.ProductRepository;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/products/query")
public class ProductQueryController {
    private final QueryGateway queryGateway;
    private final ProductRepository productRepository; // For QueryHandler logic if put here, usually separated

    public ProductQueryController(QueryGateway queryGateway, ProductRepository productRepository) {
        this.queryGateway = queryGateway;
        this.productRepository = productRepository;
    }

    @GetMapping
    public CompletableFuture<List<Product>> getAllProducts() {
        return queryGateway.query(new FindAllProductsQuery(), ResponseTypes.multipleInstancesOf(Product.class));
    }

    // Usually Query Handler sits in a Service, but for simplicity:
    @QueryHandler
    public List<Product> handle(FindAllProductsQuery query) {
        return productRepository.findAll();
    }
}
