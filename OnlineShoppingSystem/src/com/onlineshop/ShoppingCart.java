package com.onlineshop;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Customer owner;
    // product -> qty
    private Map<Product, Integer> items = new HashMap<>();

    public ShoppingCart(Customer owner) {
        this.owner = owner;
    }

    public Map<Product, Integer> getItems() { return items; }

    public void addProduct(Product product, int qty) {
        items.put(product, items.getOrDefault(product, 0) + qty);
    }

    public void removeProduct(Product product) {
        items.remove(product);
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() { return items.isEmpty(); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (items.isEmpty()) {
            sb.append("Shopping cart is empty.");
        } else {
            for (Map.Entry<Product,Integer> e : items.entrySet()) {
                sb.append("Product: ").append(e.getKey().getName())
                  .append(", Qty: ").append(e.getValue()).append("\n");
            }
        }
        return sb.toString();
    }
}
