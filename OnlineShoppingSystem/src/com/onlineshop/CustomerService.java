package com.onlineshop;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();
    private ProductService productService;
    private OrderService orderService;

    public CustomerService(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    public void createCustomer(Customer c) {
        customers.add(c);
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Customer getCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getUserId() == id) return c;
        }
        return null;
    }

    public void viewCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers.");
            return;
        }
        for (Customer c : customers) System.out.println(c.toString());
    }

    // Add product to customer's shopping cart
    public boolean addToCart(int customerId, int productId, int qty) {
        Customer c = getCustomerById(customerId);
        if (c == null) return false;
        Product p = productService.getProductById(productId);
        if (p == null) return false;
        if (qty <= 0) return false;
        c.getShoppingCart().addProduct(p, qty);
        return true;
    }

    public ShoppingCart viewCart(int customerId) {
        Customer c = getCustomerById(customerId);
        if (c == null) return null;
        return c.getShoppingCart();
    }
}
