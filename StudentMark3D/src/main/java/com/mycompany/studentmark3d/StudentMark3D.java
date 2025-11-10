/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmark3d;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class StudentMark3D {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int groups = 3;
        int studentsPerGroup = 20;
        int testsPerStudent = 5;

        // Declare 3D array: groups x students x tests
        int[][][] studentMarks = new int[groups][studentsPerGroup][testsPerStudent];

        // Input marks for each student in each group with validation
        for (int g = 0; g < groups; g++) {
            System.out.println("\nEntering marks for Group " + (g + 1) + ":");
            for (int s = 0; s < studentsPerGroup; s++) {
                System.out.println("Student " + (s + 1) + ":");
                for (int t = 0; t < testsPerStudent; t++) {
                    while (true) { // validation loop
                        System.out.print("  Test " + (t + 1) + " marks (0-100): ");
                        if (input.hasNextInt()) {
                            int mark = input.nextInt();
                            if (mark >= 0 && mark <= 100) {
                                studentMarks[g][s][t] = mark;
                                break; // valid input
                            } else {
                                System.out.println("⚠ Marks must be between 0 and 100.");
                            }
                        } else {
                            System.out.println("⚠ Invalid input. Enter a number.");
                            input.next(); // clear invalid input
                        }
                    }
                }
            }
        }

        // Display all marks + calculate totals and averages
        System.out.println("\n=== Student Marks, Totals and Averages ===");
        for (int g = 0; g < groups; g++) {
            System.out.println("\nGroup " + (g + 1) + ":");
            for (int s = 0; s < studentsPerGroup; s++) {
                int total = 0;
                System.out.print("  Student " + (s + 1) + ": ");
                for (int t = 0; t < testsPerStudent; t++) {
                    System.out.print(studentMarks[g][s][t] + " ");
                    total += studentMarks[g][s][t];
                }
                double average = total / (double) testsPerStudent;
                System.out.println(" | Total: " + total + ", Average: " + String.format("%.2f", average));
            }
        }

        input.close();
    }
}
