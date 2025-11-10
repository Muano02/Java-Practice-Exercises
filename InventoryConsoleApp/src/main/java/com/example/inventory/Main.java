package com.example.inventory;

import com.example.inventory.model.*;
import com.example.inventory.service.InventoryManager;
import com.example.inventory.util.ReportPrinter;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Entry point for the Inventory Console Application.
 * Demonstrates arrays, loops, inheritance, constructors and encapsulation.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final InventoryManager manager = new InventoryManager(100); // array capacity

    public static void main(String[] args) {
        seedData(); // add a few items to start with

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> captureNewProduct();
                case "2" -> listProducts();
                case "3" -> searchByName();
                case "4" -> updateQuantity();
                case "5" -> deleteById();
                case "6" -> printReport();
                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product");
        System.out.println("(2) List all products");
        System.out.println("(3) Search products by name");
        System.out.println("(4) Update product quantity");
        System.out.println("(5) Delete a product by ID");
        System.out.println("(6) Print inventory report");
        System.out.println("(0) Exit");
    }

    private static void seedData() {
        manager.addProduct(new PerishableProduct(1001, "Milk 2L", 28.99, 12, LocalDate.now().plusDays(5)));
        manager.addProduct(new NonPerishableProduct(1002, "USB-C Cable", 89.00, 25, 24));
        manager.addProduct(new PerishableProduct(1003, "Strawberries 250g", 34.50, 40, LocalDate.now().plusDays(3)));
    }

    private static void captureNewProduct() {
        try {
            System.out.print("Is this perishable? (y/n): ");
            boolean perishable = scanner.nextLine().trim().equalsIgnoreCase("y");

            System.out.print("Enter ID (integer): ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter unit price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter quantity: ");
            int qty = Integer.parseInt(scanner.nextLine().trim());

            if (perishable) {
                System.out.print("Enter expiry date (YYYY-MM-DD): ");
                LocalDate expiry = LocalDate.parse(scanner.nextLine().trim());
                manager.addProduct(new PerishableProduct(id, name, price, qty, expiry));
            } else {
                System.out.print("Enter warranty months: ");
                int warranty = Integer.parseInt(scanner.nextLine().trim());
                manager.addProduct(new NonPerishableProduct(id, name, price, qty, warranty));
            }
            System.out.println("Product added successfully.");
        } catch (Exception ex) {
            System.out.println("Failed to add product: " + ex.getMessage());
        }
    }

    private static void listProducts() {
        Product[] items = manager.getAll();
        if (items.length == 0) {
            System.out.println("No products found.");
            return;
        }
        System.out.printf("%-6s | %-25s | %-8s | %-8s | %-12s | %-10s%n",
                "ID", "Name", "Price", "Qty", "Type", "Extra");
        System.out.println("----------------------------------------------------------------------");
        for (Product p : items) {
            if (p == null) continue;
            String type = p instanceof PerishableProduct ? "Perishable" : "Non-Perishable";
            String extra = (p instanceof PerishableProduct per) ?
                    ("Exp: " + per.getExpiryDate()) :
                    ("Warranty: " + ((NonPerishableProduct)p).getWarrantyMonths() + "m");
            System.out.printf("%-6d | %-25s | %-8.2f | %-8d | %-12s | %-10s%n",
                    p.getId(), p.getName(), p.getUnitPrice(), p.getQuantity(), type, extra);
        }
    }

    private static void searchByName() {
        System.out.print("Enter search term: ");
        String q = scanner.nextLine().trim();
        Product[] found = manager.searchByName(q);
        if (found.length == 0) {
            System.out.println("No matches.");
            return;
        }
        for (Product p : found) {
            System.out.println(p.getId() + " - " + p.getName());
        }
    }

    private static void updateQuantity() {
        try {
            System.out.print("Enter product ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter quantity delta (e.g., +5 or -3): ");
            int delta = Integer.parseInt(scanner.nextLine().trim());
            boolean ok = manager.changeQuantity(id, delta);
            System.out.println(ok ? "Quantity updated." : "Product not found.");
        } catch (Exception ex) {
            System.out.println("Update failed: " + ex.getMessage());
        }
    }

    private static void deleteById() {
        try {
            System.out.print("Enter product ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean ok = manager.deleteById(id);
            System.out.println(ok ? "Deleted." : "Product not found.");
        } catch (Exception ex) {
            System.out.println("Delete failed: " + ex.getMessage());
        }
    }

    private static void printReport() {
        String report = ReportPrinter.buildInventoryReport(manager);
        System.out.println(report);
    }
}
