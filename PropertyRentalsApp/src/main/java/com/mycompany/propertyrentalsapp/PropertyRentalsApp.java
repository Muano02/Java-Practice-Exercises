package com.mycompany.propertyrentalsapp;

import java.util.Scanner;

public class PropertyRentalsApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Property propertyManager = new Property();

        int boxWidth = 70;
        // Startup screen
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");
        System.out.printf("│ %-68s │%n", "PROPERTY RENTALS - 2025");
        System.out.printf("│ %-68s │%n", "****************************************");
        System.out.printf("│ %-68s │%n", "Enter  (1) to launch menu or any key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");

        String start = scanner.nextLine().trim();
        if (!"1".equals(start)) {
            propertyManager.ExitPropertyApplication();
            return;
        }

        boolean running = true;
        // Main menu
        while (running) {
            System.out.println("┌" + "─".repeat(boxWidth) + "┐");
            System.out.printf("│ %-68s │%n", "Please select one of the following menu items:");
            System.out.printf("│ %-68s │%n", "    (1) Enter new property.");
            System.out.printf("│ %-68s │%n", "    (2) Search for property.");
            System.out.printf("│ %-68s │%n", "    (3) Update property.");
            System.out.printf("│ %-68s │%n", "    (4) Delete a property.");
            System.out.printf("│ %-68s │%n", "    (5) Print property report - 2025");
            System.out.printf("│ %-68s │%n", "    (6) Exit Application.");
            System.out.println("└" + "─".repeat(boxWidth) + "┘");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    running = propertyManager.EnterProperty(scanner);
                    break;
                case "2":
                    running = propertyManager.SearchProperty(scanner);
                    break;
                case "3":
                    running = propertyManager.UpdateProperty(scanner);
                    break;
                case "4":
                    running = propertyManager.DeleteProperty(scanner);
                    break;
                case "5":
                    running = propertyManager.PropertyRentalReport(scanner);
                    break;
                case "6":
                default:
                    running = false;
                    break;
            }
        }
        propertyManager.ExitPropertyApplication();
    }
}
