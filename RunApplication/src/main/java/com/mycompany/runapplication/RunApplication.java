/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.runapplication;

import java.util.Scanner;

/**
 * Main application class for Road Construction Report Handles user input and
 * generates road construction reports
 *
 * @author muano
 */
public class RunApplication {

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        int boxWidth = 70;
        
// Print top border
        System.out.println("┌" + "─".repeat(boxWidth) + "┐");

        // Get city input inside border
        System.out.print("│ Enter the city for road construction: ");
        String city = scanner.nextLine();
        // Get total roads input inside border
        System.out.print("│ Enter the total road construction for " + city + ": ");
        int totalRoads = scanner.nextInt();
        System.out.println("│" + " ".repeat(boxWidth) + "│");

// Create report object
        RoadConstructionReport report = new RoadConstructionReport(city, totalRoads);

// Print report inside the border
        System.out.println("│ ROAD CONSTRUCTION REPORT" + " ".repeat(boxWidth - 25) + "│");
        System.out.println("│" + "*".repeat(25) + " ".repeat(boxWidth - 25) + "│");

// Print report content
        report.printRoadsConstructedReport(boxWidth);

// Bottom stars
        System.out.println("│" + "*".repeat(25) + " ".repeat(boxWidth - 25) + "│");

// Bottom border
        System.out.println("└" + "─".repeat(boxWidth) + "┘");
        scanner.close();

    }
}
