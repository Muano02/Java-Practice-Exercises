/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.gymmembertracker;

/**
 *
 * @author muano
 */
import java.time.LocalDate;
import java.util.Scanner;

public class GymMemberTracker {

    // Scanner for user input
    private static final Scanner scanner = new Scanner(System.in);

    // MemberManager to store and manage gym members (max 100 members)
    private static final MemberManager manager = new MemberManager(100);

    public static void main(String[] args) {
        // Seed initial data
        seedData();

        boolean running = true;
        while (running) {
            printMenu();                  // Display menu
            String choice = scanner.nextLine().trim();

            // Menu option selection
            switch (choice) {
                case "1" ->
                    registerMember(); // Add new member
                case "2" ->
                    listMembers();    // List all members
                case "3" ->
                    searchMember();   // Search member by name
                case "4" ->
                    deleteMember();   // Delete member by ID
                case "5" ->
                    printReport();    // Print membership report
                case "0" ->
                    running = false;  // Exit the program
                default ->
                    System.out.println("\n[!] Invalid option. Please try again.\n");
            }
        }

        System.out.println("\nThank you for using FitTrack. Goodbye!\n");
    }

    // Print the main menu
    private static void printMenu() {
        System.out.println("\n" + "*".repeat(50));
        System.out.println("*            FITTRACK GYM MEMBER MANAGER       *");
        System.out.println("*".repeat(50));
        System.out.println("1. Register a new member");
        System.out.println("2. List all members");
        System.out.println("3. Search member by name");
        System.out.println("4. Delete member");
        System.out.println("5. Print membership report");
        System.out.println("0. Exit");
        System.out.print("\nEnter your choice: ");
    }

    // Add sample members for demonstration
    private static void seedData() {
        manager.addMember(new StandardMember(1001, "John Smith", LocalDate.now().minusDays(10)));
        manager.addMember(new PremiumMember(1002, "Alice Johnson", LocalDate.now().minusMonths(1)));
    }

    // Register a new member
    private static void registerMember() {
        try {
            System.out.println("\n--- Register New Member ---");
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Membership Type (S = Standard, P = Premium): ");
            String type = scanner.nextLine().trim().toUpperCase();

            // Create member based on type
            if (type.equals("S")) {
                manager.addMember(new StandardMember(id, name, LocalDate.now()));
            } else if (type.equals("P")) {
                manager.addMember(new PremiumMember(id, name, LocalDate.now()));
            } else {
                System.out.println("[!] Invalid type. Registration cancelled.");
                return;
            }

            System.out.println("[✓] Member registered successfully!");
        } catch (Exception e) {
            System.out.println("[!] Error: " + e.getMessage());
        }
    }

    // List all members in a formatted table
    private static void listMembers() {
        System.out.println("\n--- All Gym Members ---");
        Member[] members = manager.getAll();

        if (members.length == 0) {
            System.out.println("No members found.");
        } else {
            // Print table header
            System.out.printf("%-6s %-20s %-10s %-12s %-12s %-8s\n",
                    "ID", "Name", "Type", "Join Date", "Expiry", "DaysLeft");
            System.out.println("-".repeat(75));

            // Print each member's details
            for (Member m : members) {
                System.out.printf("%-6d %-20s %-10s %-12s %-12s %-8d\n",
                        m.getId(), m.getName(), m.getType(),
                        m.getJoinDate(), m.getExpiryDate(), m.daysLeft());
            }
        }
    }

    // Search members by name
    private static void searchMember() {
        System.out.print("\nEnter name to search: ");
        String q = scanner.nextLine().trim();
        Member[] found = manager.searchByName(q);

        if (found.length == 0) {
            System.out.println("[!] No members found with name: " + q);
        } else {
            // Print search results
            System.out.printf("\n%-6s %-20s %-10s\n", "ID", "Name", "Type");
            System.out.println("-".repeat(40));
            for (Member m : found) {
                System.out.printf("%-6d %-20s %-10s\n", m.getId(), m.getName(), m.getType());
            }
        }
    }

    // Delete a member by ID
    private static void deleteMember() {
        System.out.print("\nEnter member ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        boolean removed = manager.deleteById(id);
        System.out.println(removed ? "[✓] Member deleted." : "[!] Member not found.");
    }

    // Print formatted membership report
    private static void printReport() {
        System.out.println("\n" + ReportPrinter.buildReport(manager));
    }
}
