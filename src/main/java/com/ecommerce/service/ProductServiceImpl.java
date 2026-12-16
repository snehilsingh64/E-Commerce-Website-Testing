package com.ecommerce.service;

import com.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Local simulation of a product catalog service.
 * Uses an encapsulated in-memory list of fictional products.
 * This class does not connect to or automate the live website.
 */
public class ProductServiceImpl implements ProductService {

    private final List<Product> products;

    public ProductServiceImpl() {
        this.products = new ArrayList<>();
        this.products.add(new Product(1, "Blue Cotton T-Shirt", "Men",
                "Soft crew-neck cotton t-shirt for daily wear", 499.0));
        this.products.add(new Product(2, "Classic Denim Jeans", "Men",
                "Slim-fit stretch denim jeans", 1299.0));
        this.products.add(new Product(3, "Floral Summer Dress", "Women",
                "Lightweight knee-length cotton dress", 999.0));
        this.products.add(new Product(4, "Running Sneakers", "Footwear",
                "Breathable cushioned sports shoes", 1999.0));
    }

    @Override
    public List<Product> getAllProducts() {
        return Collections.unmodifiableList(products);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return Collections.emptyList();
        }
        String query = keyword.trim().toLowerCase();
        List<Product> matches = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(query)
                    || product.getCategory().toLowerCase().contains(query)) {
                matches.add(product);
            }
        }
        return matches;
    }

    @Override
    public Product getProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
}
