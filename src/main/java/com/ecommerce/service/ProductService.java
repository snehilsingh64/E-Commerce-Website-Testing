package com.ecommerce.service;

import com.ecommerce.model.Product;
import java.util.List;

/**
 * Defines product catalog operations for local simulation.
 * Demonstrates Abstraction by hiding catalog storage and search details from tests.
 */
public interface ProductService {

    List<Product> getAllProducts();

    List<Product> searchProducts(String keyword);

    Product getProductById(int id);
}
