package com.ecommerce.model;

/**
 * Represents a fictional product for local catalog simulation.
 * Demonstrates Encapsulation by keeping all product fields private
 * and providing controlled read access through public getters.
 */
public class Product {

    private final int id;
    private final String name;
    private final String category;
    private final String description;
    private final double price;

    public Product(int id, String name, String category, String description, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }
}
