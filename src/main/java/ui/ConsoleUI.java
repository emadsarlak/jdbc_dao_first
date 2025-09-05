package ui;

import service.CustomerService;
import service.ProductService;
import service.OrderService;

import java.math.BigDecimal;
import java.util.Scanner;

public class ConsoleUI {
    private final CustomerService customerService;
    private final ProductService productService;
    private final OrderService orderService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(CustomerService cs, ProductService ps, OrderService os) {
        this.customerService = cs;
        this.productService = ps;
        this.orderService = os;
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Manage Customers");
            System.out.println("2. Manage Products");
            System.out.println("3. Manage Orders");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> customerMenu();
                case 2 -> productMenu();
                case 3 -> orderMenu();
                case 4 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private void customerMenu() {
        System.out.println("\n--- Customers ---");
        System.out.println("1. Add");
        System.out.println("2. Update");
        System.out.println("3. Delete");
        System.out.println("4. Get by ID");
        System.out.println("5. List All");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                customerService.addCustomer(name, email);
            }
            case 2 -> {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("New Name: ");
                String name = scanner.nextLine();
                System.out.print("New Email: ");
                String email = scanner.nextLine();
                customerService.updateCustomer(id, name, email);
            }
            case 3 -> {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                customerService.deleteCustomer(id);
            }
            case 4 -> {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                customerService.getCustomer(id);
            }
            case 5 -> customerService.listCustomers();
        }
    }

    private void productMenu() {
        System.out.println("\n--- Products ---");
        System.out.println("1. Add");
        System.out.println("2. Update");
        System.out.println("3. Delete");
        System.out.println("4. Get by ID");
        System.out.println("5. List All");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Price: ");
                String priceStr = scanner.nextLine();
                BigDecimal price = new BigDecimal(priceStr);
                productService.addProduct(name, price);
            }
            case 2 -> {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("New Name: ");
                String name = scanner.nextLine();
                System.out.print("New Price: ");
                String priceStr = scanner.nextLine();
                BigDecimal price = new BigDecimal(priceStr);
                productService.updateProduct(id, name, price);
            }
            case 3 -> {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                productService.deleteProduct(id);
            }
            case 4 -> {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                productService.getProduct(id);
            }
            case 5 -> productService.listProducts();
        }
    }


    private void orderMenu() {
        System.out.println("\n--- Orders ---");
        System.out.println("1. Add");
        System.out.println("2. Update");
        System.out.println("3. Delete");
        System.out.println("4. Get by ID");
        System.out.println("5. List All");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> {
                System.out.print("Customer ID: ");
                int cid = scanner.nextInt();
                System.out.print("Product ID: ");
                int pid = scanner.nextInt();
                System.out.print("Quantity: ");
                int qty = scanner.nextInt();
                orderService.addOrder(cid, pid, qty);
            }
            case 2 -> {
                System.out.print("Order ID: ");
                int id = scanner.nextInt();
                System.out.print("Customer ID: ");
                int cid = scanner.nextInt();
                System.out.print("Product ID: ");
                int pid = scanner.nextInt();
                System.out.print("Quantity: ");
                int qty = scanner.nextInt();
                orderService.updateOrder(id, cid, pid, qty);
            }
            case 3 -> {
                System.out.print("Order ID: ");
                int id = scanner.nextInt();
                orderService.deleteOrder(id);
            }
            case 4 -> {
                System.out.print("Order ID: ");
                int id = scanner.nextInt();
                orderService.getOrder(id);
            }
            case 5 -> orderService.listOrders();
        }
    }
}
