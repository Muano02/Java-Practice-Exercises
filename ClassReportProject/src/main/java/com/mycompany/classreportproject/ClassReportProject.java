/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.classreportproject;

import java.util.Scanner;
/**
 *
 * @author muano
 */
public class ClassReportProject {

    public static void main(String[] args) {
        // Declare arrays for learner names and marks
        String[] names = new String[10];
        int[] marks = new int[10];

        // Declare and initialise variables for calculations
        int totalMarks = 0;
        double average = 0.0; // Use double for average
        int highestMark = 0;         // Initialize to the lowest possible mark
        int lowestMark = 100;        // Initialize to the highest possible mark
        String highestMarkName = ""; // Or "N/A" initially
        String lowestMarkName = "";  // Or "N/A" initially

        Scanner scanner = new Scanner(System.in);

        // INPUT SECTION: Get name and mark for 10 learners
        System.out.println("--- ENTER LEARNER DATA ---");
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter learner " + (i + 1) + "'s name: ");
            names[i] = scanner.nextLine();

            System.out.print("Enter learner " + names[i] + "'s mark (0 - 100): ");
            marks[i] = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character left by nextInt()

            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print("Invalid mark! Please enter a value between 0 and 100: ");
                marks[i] = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character
            }

            // Add to total for average calculation
            totalMarks = totalMarks + marks[i];

            // Check for highest mark
            if (marks[i] > highestMark) {
                highestMark = marks[i];
                highestMarkName = names[i];
            }

            // Check for lowest mark
            if (marks[i] < lowestMark) {
                lowestMark = marks[i];
                lowestMarkName = names[i];
            }
        }

        // PROCESS: Calculate average
        // Ensure at least one student exists to avoid division by zero, though fixed at 10 here.
        if (names.length > 0) {
            average = (double) totalMarks / names.length; // Cast to double for precision
        }

        // OUTPUT SECTION: Display class report
        System.out.println("\nCLASS REPORT");
        System.out.printf("%-20s %-15s %-15s\n", "NAME", "MARK ACHIEVED", "CATEGORY"); // Formatted output
        System.out.println("----------------------------------------------------"); // Separator

        for (int i = 0; i < 10; i++) {
            String category;
            if (marks[i] >= 75) {
                category = "Distinction";
            } else if (marks[i] >= 50) {
                category = "Pass";
            } else {
                category = "Fail";
            }
            System.out.printf("%-20s %-15d %-15s\n", names[i], marks[i], category);
        }
        System.out.println("----------------------------------------------------"); // Separator

        // OUTPUT: Final summary
        System.out.println(); // Blank line for spacing
        System.out.printf("AVERAGE CLASS MARK: %.2f%%\n", average); // Format average to 2 decimal places
        System.out.println("HIGHEST MARK: " + highestMarkName + " (" + highestMark + ")");
        System.out.println("LOWEST MARK: " + lowestMarkName + " (" + lowestMark + ")");

        scanner.close(); // Close the scanner
    }
} 
    

