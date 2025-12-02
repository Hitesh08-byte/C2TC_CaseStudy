package com.onlineshop;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService(productService);
        AdminService adminService = new AdminService(productService, orderService);
        CustomerService customerService = new CustomerService(productService, orderService);

        // sample products (optional starter data)
        productService.addProduct(new Product(101, "T-Shirt", 560.0, 100));
        productService.addProduct(new Product(102, "Trouser", 1400.0, 50));

        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            System.out.println("\n1. Admin Menu\n2. Customer Menu\n3. Exit\nChoose an option:");
            int mainChoice = parseIntSafe(sc.nextLine());
            switch (mainChoice) {
                case 1: adminMenu(sc, adminService, productService, orderService); break;
                case 2: customerMenu(sc, customerService, productService, orderService); break;
                case 3: exit = true; System.out.println("Exiting..."); break;
                default: System.out.println("Invalid option.");
            }
        }
        sc.close();
    }

    private static void adminMenu(Scanner sc, AdminService adminService, ProductService productService, OrderService orderService) {
        boolean back = false;
        while (!back) {
            System.out.println("\nAdmin Menu:\n1. Add Product\n2. Remove Product\n3. View Products\n4. Create Admin\n5. View Admins\n6. Update Order Status\n7. View Orders\n8. Return\nChoose an option:");
            int c = parseIntSafe(sc.nextLine());
            switch (c) {
                case 1:
                    System.out.print("Enter Product ID: "); int pid = parseIntSafe(sc.nextLine());
                    System.out.print("Enter Product Name: "); String name = sc.nextLine();
                    System.out.print("Enter Product Price: "); double price = parseDoubleSafe(sc.nextLine());
                    System.out.print("Enter Stock Quantity: "); int stock = parseIntSafe(sc.nextLine());
                    productService.addProduct(new Product(pid, name, price, stock));
                    System.out.println("Product added successfully!");
                    break;
                case 2:
                    System.out.print("Enter Product ID to remove: "); int rid = parseIntSafe(sc.nextLine());
                    if (productService.removeProduct(rid)) System.out.println("Product removed.");
                    else System.out.println("Product not found.");
                    break;
                case 3:
                    System.out.println("Products:");
                    productService.viewProducts();
                    break;
                case 4:
                    System.out.print("Enter Admin ID: "); int aid = parseIntSafe(sc.nextLine());
                    System.out.print("Enter Admin username: "); String aname = sc.nextLine();
                    System.out.print("Enter Admin email: "); String aemail = sc.nextLine();
                    adminService.createAdmin(new Admin(aid, aname, aemail));
                    System.out.println("Admin created.");
                    break;
                case 5:
                    System.out.println("Admins:");
                    adminService.viewAdmins();
                    break;
                case 6:
                    System.out.print("Enter Order ID: "); int oid = parseIntSafe(sc.nextLine());
                    System.out.print("Enter new status (Completed/Delivered/Cancelled): "); String status = sc.nextLine();
                    if (adminService.updateOrderStatus(oid, status)) System.out.println("Order status updated.");
                    else System.out.println("Order not found.");
                    break;
                case 7:
                    System.out.println("Orders:");
                    orderService.viewAllOrders();
                    break;
                case 8:
                    back = true;
                    System.out.println("Exiting Admin...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void customerMenu(Scanner sc, CustomerService customerService, ProductService productService, OrderService orderService) {
        boolean back = false;
        while (!back) {
            System.out.println("\nCustomer Menu:\n1. Create Customer\n2. View Customers\n3. Place Order\n4. View Orders\n5. View Products\n6. Return\nChoose an option:");
            int c = parseIntSafe(sc.nextLine());
            switch (c) {
                case 1:
                    System.out.print("Enter User ID: "); int uid = parseIntSafe(sc.nextLine());
                    System.out.print("Enter Username: "); String uname = sc.nextLine();
                    System.out.print("Enter Email: "); String uemail = sc.nextLine();
                    System.out.print("Enter Address: "); String addr = sc.nextLine();
                    customerService.createCustomer(new Customer(uid, uname, uemail, addr));
                    System.out.println("Customer created successfully!");
                    break;
                case 2:
                    System.out.println("Customers:");
                    customerService.viewCustomers();
                    break;
                case 3:
                    System.out.print("Enter Customer ID: "); int cid = parseIntSafe(sc.nextLine());
                    Customer customer = customerService.getCustomerById(cid);
                    if (customer == null) { System.out.println("Customer not found."); break; }
                    // enter products into cart
                    while (true) {
                        System.out.print("Enter Product ID to add to order (or -1 to complete): ");
                        int pid = parseIntSafe(sc.nextLine());
                        if (pid == -1) break;
                        Product p = productService.getProductById(pid);
                        if (p == null) { System.out.println("Product not found."); continue; }
                        System.out.print("Enter quantity: "); int qty = parseIntSafe(sc.nextLine());
                        if (qty <= 0) { System.out.println("Enter positive quantity."); continue; }
                        customer.getShoppingCart().addProduct(p, qty);
                        System.out.println("Added " + qty + " of " + p.getName() + " to cart.");
                    }
                    // place order
                    Order order = orderService.createOrderFromCart(customer);
                    if (order != null) System.out.println("Order placed successfully!");
                    else System.out.println("Order could not be placed.");
                    break;
                case 4:
                    System.out.print("Enter Customer ID: "); int viewCid = parseIntSafe(sc.nextLine());
                    Customer cst = customerService.getCustomerById(viewCid);
                    if (cst == null) { System.out.println("Customer not found."); break; }
                    List<Order> orders = cst.getOrders();
                    if (orders.isEmpty()) System.out.println("No orders for this customer.");
                    else for (Order o : orders) System.out.println(o.toString());
                    break;
                case 5:
                    System.out.println("Products:");
                    productService.viewProducts();
                    break;
                case 6:
                    back = true;
                    System.out.println("Exiting Customer Menu...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static int parseIntSafe(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return -1; }
    }

    private static double parseDoubleSafe(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0.0; }
    }
}
