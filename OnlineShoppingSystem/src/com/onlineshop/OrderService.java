package com.onlineshop;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderService {
    private List<Order> orders = new ArrayList<>();
    private ProductService productService;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    public Order createOrderFromCart(Customer customer) {
        ShoppingCart cart = customer.getShoppingCart();
        if (cart == null || cart.isEmpty()) return null;

        // check stock for each item first
        for (Map.Entry<Product, Integer> e : cart.getItems().entrySet()) {
            Product p = productService.getProductById(e.getKey().getProductId());
            if (p == null) return null;
            if (p.getStockQuantity() < e.getValue()) {
                // insufficient stock -> do not place order
                System.out.println("Insufficient stock for product: " + p.getName());
                return null;
            }
        }

        // create order and reduce stocks
        Order order = new Order(customer);
        for (Map.Entry<Product, Integer> e : cart.getItems().entrySet()) {
            Product p = productService.getProductById(e.getKey().getProductId());
            int qty = e.getValue();
            order.addProduct(p, qty);
            p.setStockQuantity(p.getStockQuantity() - qty);
        }

        orders.add(order);
        customer.addOrder(order);
        cart.clear();
        return order;
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        List<Order> res = new ArrayList<>();
        for (Order o : orders) {
            if (o.getCustomer().equals(customer)) res.add(o);
        }
        return res;
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(int id) {
        for (Order o : orders) if (o.getOrderId() == id) return o;
        return null;
    }

    public void viewAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders placed yet.");
            return;
        }
        for (Order o : orders) System.out.println(o.toString());
    }
}
