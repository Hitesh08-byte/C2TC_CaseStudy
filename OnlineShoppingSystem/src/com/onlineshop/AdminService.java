package com.onlineshop;

import java.util.ArrayList;
import java.util.List;

public class AdminService {
    private List<Admin> admins = new ArrayList<>();
    private ProductService productService;
    private OrderService orderService;

    public AdminService(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    public void createAdmin(Admin admin) {
        admins.add(admin);
    }

    public List<Admin> getAllAdmins() {
        return admins;
    }

    public void viewAdmins() {
        if (admins.isEmpty()) {
            System.out.println("No admins.");
        } else {
            for (Admin a : admins) System.out.println(a.toString());
        }
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        Order o = orderService.getOrderById(orderId);
        if (o == null) return false;
        o.setStatus(newStatus);
        return true;
    }

    public ProductService getProductService() { return productService; }
}
