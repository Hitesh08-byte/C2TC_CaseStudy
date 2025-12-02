package com.onlineshop;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public boolean removeProduct(int productId) {
        return products.removeIf(p -> p.getProductId() == productId);
    }

    public Product getProductById(int productId) {
        for (Product p : products) {
            if (p.getProductId() == productId) return p;
        }
        return null;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            for (Product p : products) {
                System.out.println(p.toString());
            }
        }
    }
}
