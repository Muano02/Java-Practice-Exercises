package com.mycompany.propertyrentalsapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Business logic for managing rental properties in memory.
 */
public class Property {

    private final List<PropertyModel> properties = new ArrayList<>();

    public List<PropertyModel> getProperties() {
        return properties;
    }

    // 1.2 EnterProperty: console workflow
    public boolean EnterProperty(Scanner scanner) {
        int boxWidth = 70;
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");
        System.out.printf("│ %-68s │%n", "ENTER A PROPERTY FOR RENTAL");
        System.out.printf("│ %-68s │%n", "********************");

        System.out.print("│ Enter the property id: ");
        String id = scanner.nextLine().trim();

        System.out.print("│ Enter the property address: ");
        String address = scanner.nextLine().trim();

        double amount = promptValidAmount(scanner, boxWidth);

        System.out.print("│ Enter the property agent: ");
        String agent = scanner.nextLine().trim();

        properties.add(new PropertyModel(id, address, amount, agent));

        System.out.printf("│ %-68s │%n", "New property processed successfully! ! !");
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // 1.3 Amount validation helper
    public boolean PropertyAmountValidation(String input) {
        try {
            double value = Double.parseDouble(input.trim());
            return value >= 1500.0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public double promptValidAmount(Scanner scanner, int boxWidth) {
        while (true) {
            System.out.print("│ Enter the property rental price per month: ");
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value >= 1500.0) {
                    return value;
                }
                System.out.printf("│ %-68s │%n", "You have entered a invalid amount ! ! !");
                System.out.printf("│ %-68s │%n", "Please re-enter the property rental amount >> ");
            } catch (NumberFormatException ex) {
                System.out.printf("│ %-68s │%n", "You have entered a invalid amount ! ! !");
                System.out.printf("│ %-68s │%n", "Please re-enter the property rental amount >> ");
            }
        }
    }

    // 1.5 Search functionality (logic)
    public PropertyModel SearchProperty(String propertyId) {
        Optional<PropertyModel> match = properties.stream()
                .filter(p -> p.PropertyId.equals(propertyId))
                .findFirst();
        return match.orElse(null);
    }

    // 1.5 Console search
    public boolean SearchProperty(Scanner scanner) {
        int boxWidth = 70;
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");
        System.out.print("│ Enter the property id to search: ");
        String id = scanner.nextLine().trim();
        System.out.println("│" + "-".repeat(45) + " ".repeat(boxWidth - 45) + "│");

        PropertyModel found = SearchProperty(id);
        if (found != null) {
            System.out.printf("│ %-68s │%n", "PROPERTY ID: " + found.PropertyId);
            System.out.printf("│ %-68s │%n", "PROPERTY ADDRESS: " + found.PropertyAddress);
            System.out.printf("│ %-68s │%n", "PROPERTY RENTAL AMOUNT: R" + found.PropertyRentalAmount);
            System.out.printf("│ %-68s │%n", "PROPERTY AGENT: " + found.AgentName);
        } else {
            System.out.printf("│ %-68s │%n", "Rental property with property Id: " + id + " was not found!");
        }
        System.out.println("│" + "-".repeat(45) + " ".repeat(boxWidth - 45) + "│");
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // 1.6 Update functionality (logic)
    public boolean UpdateProperty(String propertyId, String newAddress, Double newAmount, String newAgent) {
        PropertyModel existing = SearchProperty(propertyId);
        if (existing == null) {
            return false;
        }
        if (newAddress != null) {
            existing.PropertyAddress = newAddress;
        }
        if (newAmount != null) {
            existing.PropertyRentalAmount = newAmount;
        }
        if (newAgent != null) {
            existing.AgentName = newAgent;
        }
        return true;
    }

    // 1.6 Console update
    public boolean UpdateProperty(Scanner scanner) {
        int boxWidth = 70;
        System.out.println("┌" + "─".repeat(boxWidth) + "" + "┐");
        System.out.print("│ Enter the property Id to update: ");
        String id = scanner.nextLine().trim();
        PropertyModel existing = SearchProperty(id);
        if (existing == null) {
            System.out.printf("│ %-68s │%n", "Rental property with property Id: " + id + " was not found!");
            System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
            System.out.println("└" + "─".repeat(boxWidth) + "┘");
            String againNF = scanner.nextLine().trim();
            return "1".equals(againNF);
        }
        System.out.print("│ Enter the property address: ");
        String address = scanner.nextLine().trim();
        double amount = promptValidAmount(scanner, boxWidth);
        System.out.print("│ Enter the property agent: ");
        String agent = scanner.nextLine().trim();
        UpdateProperty(id, address, amount, agent);
        System.out.printf("│ %-68s │%n", "Enter (1) to launch menu or any other key to exit");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // 1.7 Delete functionality (logic)
    public boolean DeleteProperty(String propertyId) {
        PropertyModel existing = SearchProperty(propertyId);
        if (existing == null) {
            return false;
        }
        return properties.remove(existing);
    }

    public boolean DeleteProperty(Scanner scanner) {
        int boxWidth = 82;
        int contentWidth = boxWidth - 2; // space for borders

        // Helper to print wrapped text inside the box
        java.util.function.Consumer<String> printBoxed = (text) -> {
            for (int i = 0; i < text.length(); i += contentWidth) {
                int end = Math.min(i + contentWidth, text.length());
                System.out.printf("│ %-" + contentWidth + "s │%n", text.substring(i, end));
            }
        };

        // Top border
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");

        // Prompt for property id
        System.out.print("│ Enter the property id to delete : ");
        String id = scanner.nextLine().trim();

        // Confirmation message wrapped
        String confirmMsg = "Are you sure you want to delete property " + id
                + " from the system? Yes (y) to delete.";
        printBoxed.accept(confirmMsg);

        // Prompt for confirmation inside the box
        System.out.print("│ "); // left border
        String confirm = scanner.nextLine().trim();

        // Separator after confirmation
        printBoxed.accept("-".repeat(45) + " ".repeat(contentWidth - 45));

        // Result message
        if (confirm.equalsIgnoreCase("y")) {
            boolean deleted = DeleteProperty(id);
            String resultMsg = deleted
                    ? "Property with property Id: " + id + " WAS deleted!"
                    : "Rental property with property Id: " + id + " was not found!";
            printBoxed.accept(resultMsg);
        } else {
            printBoxed.accept("Delete cancelled.");
        }

        // Footer and menu prompt
        printBoxed.accept("-".repeat(45) + " ".repeat(contentWidth - 45));
        printBoxed.accept("Enter (1) to launch menu or any other key to exit");

        // Bottom border
        System.out.println("└" + "─".repeat(boxWidth) + "┘");

        // Menu choice
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // 1.8 Report
    public boolean PropertyRentalReport(Scanner scanner) {
        int boxWidth = 70;
        StringBuilder sb = new StringBuilder();

        if (properties.isEmpty()) {
            sb.append("-".repeat(45) + " ".repeat(boxWidth - 45)).append("\n");
            sb.append("NO PROPERTIES AVAILABLE TO DISPLAY\n");
            sb.append("-".repeat(45) + " ".repeat(boxWidth - 45)).append("\n");
        } else {
            for (int i = 0; i < properties.size(); i++) {
                PropertyModel p = properties.get(i);
                sb.append("\nPROPERTY ").append(i + 1).append("\n");
                sb.append("-".repeat(45) + " ".repeat(boxWidth - 45)).append("\n");
                sb.append("PROPERTY ID: ").append(p.PropertyId).append("\n");
                sb.append("PROPERTY ADDRESS: ").append(p.PropertyAddress).append("\n");
                sb.append("PROPERTY RENTAL AMOUNT: R").append(p.PropertyRentalAmount).append("\n");
                sb.append("PROPERTY AGENT:  ").append(p.AgentName).append("\n");
                sb.append("-".repeat(45) + " ".repeat(boxWidth - 45)).append("\n");
            }
        }
        sb.append("Enter (1) to launch menu or any other key to exit");

        String[] lines = sb.toString().split("\n");
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");
        for (String line : lines) {
            if (line.startsWith("*") || line.startsWith("-")) {
                System.out.printf("│%s│%n", line);
            } else {
                System.out.printf("│ %-68s │%n", line);
            }
        }
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
        String again = scanner.nextLine().trim();
        return "1".equals(again);
    }

    // 1.10 Exit
    public void ExitPropertyApplication() {
        int boxWidth = 70;
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");
        System.out.printf("│ %-68s │%n", "Exiting application...");
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
    }
}
