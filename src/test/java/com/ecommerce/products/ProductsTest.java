package com.ecommerce.products;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;
import com.ecommerce.service.ProductServiceImpl;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * TestNG tests for local product catalog simulation.
 * Note: These tests verify local Java logic only, not the live website.
 */
public class ProductsTest {

    private ProductService productService;

    @BeforeMethod
    public void setUp() {
        productService = new ProductServiceImpl();
    }

    // Test 1: Available products list
    @Test
    public void testAvailableProducts() {
        List<Product> products = productService.getAllProducts();
        Assert.assertNotNull(products, "Product list should not be null");
        Assert.assertEquals(products.size(), 4, "Catalog should contain 4 fictional products");
    }

    // Test 2: Existing product search
    @Test
    public void testExistingProductSearch() {
        List<Product> results = productService.searchProducts("T-Shirt");
        Assert.assertFalse(results.isEmpty(), "Search for an existing product should return matches");
        Assert.assertEquals(results.get(0).getName(), "Blue Cotton T-Shirt",
                "Matching product name should be Blue Cotton T-Shirt");
    }

    // Test 3: Non-existing product search
    @Test
    public void testNonExistingProductSearch() {
        List<Product> results = productService.searchProducts("Laptop");
        Assert.assertTrue(results.isEmpty(), "Search for a non-existing product should return empty list");
    }

    // Test 4: Product details
    @Test
    public void testProductDetails() {
        Product product = productService.getProductById(1);
        Assert.assertNotNull(product, "Product with ID 1 should exist");
        Assert.assertEquals(product.getId(), 1, "Product ID should match");
        Assert.assertEquals(product.getName(), "Blue Cotton T-Shirt", "Product name should match");
        Assert.assertEquals(product.getCategory(), "Men", "Product category should match");
        Assert.assertFalse(product.getDescription().isBlank(), "Product description should not be blank");
    }

    // Test 5: Product price
    @Test
    public void testProductPrice() {
        Product product = productService.getProductById(1);
        Assert.assertNotNull(product, "Product with ID 1 should exist");
        Assert.assertTrue(product.getPrice() > 0, "Product price should be greater than zero");
        Assert.assertEquals(product.getPrice(), 499.0, "Product price should match expected value");
    }

    // Test 6: Empty search keyword
    @Test
    public void testEmptyProductSearch() {
        List<Product> results = productService.searchProducts("");
        Assert.assertTrue(results.isEmpty(), "Empty search keyword should return empty list");
    }
}
