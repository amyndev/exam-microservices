package com.amyndev.inventoryservice.query.repositories;

import com.amyndev.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
