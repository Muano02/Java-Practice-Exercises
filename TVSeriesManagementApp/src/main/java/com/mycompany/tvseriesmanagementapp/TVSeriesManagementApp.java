/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tvseriesmanagementapp;

import java.util.Scanner;

/**
 *
 * @author muano
 */
/*
 * Main class: shows the menu and delegates to the Serie manager.
 */
public class TVSeriesManagementApp {

    public static void main(String[] args) {
        // Create shared scanner and the series manager
        Scanner scanner = new Scanner(System.in);

        Serie serieManager = new Serie();

        // Start banner using box-drawing characters (simple println)
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.println("│ LATEST SERIES - 2025                          │");
        System.out.println("│ ******************************************    │");
        System.out.println("│ Enter (1) to launch menu or any key to exit   │");
        System.out.println("└───────────────────────────────────────────────┘");

        // Proceed only if user enters 1 and presses Enter
        String start = scanner.nextLine().trim();
        if (!"1".equals(start)) {
            serieManager.ExitSeriesApplication();
            return;
        }

        // Main menu loop
        boolean running = true;
        while (running) {

            System.out.println("┌───────────────────────────────────────────────┐");
            System.out.println("│Please select one of the following menu item:  │");
            System.out.println("│ (1) Capture a new series.                     │");
            System.out.println("│ (2) Search for a series.                      │");
            System.out.println("│ (3) Update series age restriction.            │");
            System.out.println("│ (4) Delete a series.                          │");
            System.out.println("│ (5) Print series report - 2025                │");
            System.out.println("│ (6) Exit Application.                         │");
            System.out.println("│                                               │");
            System.out.println("│    Enter choice (1-6):                        │");
            System.out.println("└───────────────────────────────────────────────┘");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "Capture a new series.":
                case "1":
                    // Capture new series details
//                    serieManager.CaptureSeries(scanner);
                    running = serieManager.CaptureSeries(scanner);

                    break;
                case "Search for a series.":
                case "2":
                    // Search for a series by id
                    running = serieManager.SearchSeries(scanner);
                    break;
                case "Update series age restriction.":
                case "3":
                    // Update existing series (name, age, episodes)
                    running = serieManager.UpdateSeries(scanner);
                    break;
                case "Delete a series.":
                case "4":
                    // Delete a series by id with confirmation
                    running = serieManager.DeleteSeries(scanner);
                    break;
                case "Print series report - 2025":
                case "5":
                    // Print all series in report format
                    running = serieManager.PrintSeriesReport(scanner);

                    break;
                case "Exit Application.":
                case "6":
                default:
                    // Exit loop when user chooses to close the app1lication
                    running = false;
                    break;
            }
        }
        // Goodbye message
        serieManager.ExitSeriesApplication();
    }
}
