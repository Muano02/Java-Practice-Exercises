/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.icemarks;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class ICEMarks {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] iceMarks = new int[20][];

        // Assign number of tasks dynamically
        for (int i = 0; i < iceMarks.length; i++) {
            int numTasks = 0;

            // Validate number of tasks (3 to 6)
            while (true) {
                System.out.print("Enter number of ICE tasks for student " + (i + 1) + " (3-6): ");
                if (input.hasNextInt()) {
                    numTasks = input.nextInt();
                    if (numTasks >= 3 && numTasks <= 6) {
                        break;
                    } else {
                        System.out.println("⚠ Number of tasks must be between 3 and 6. Try again.");
                    }
                } else {
                    System.out.println("⚠ Invalid input. Please enter a whole number.");
                    input.next(); // clear invalid input
                }
            }

            iceMarks[i] = new int[numTasks];

            // Input marks for this student with validation
            for (int j = 0; j < numTasks; j++) {
                while (true) {
                    System.out.print("Enter mark for task " + (j + 1) + " (0-100): ");
                    if (input.hasNextInt()) {
                        int mark = input.nextInt();
                        if (mark >= 0 && mark <= 100) {
                            iceMarks[i][j] = mark;
                            break;
                        } else {
                            System.out.println("⚠ Mark must be between 0 and 100. Try again.");
                        }
                    } else {
                        System.out.println("⚠ Invalid input. Please enter a numeric mark.");
                        input.next(); // clear invalid input
                    }
                }
            }
        }

        // Display all marks
        System.out.println("\nMarks for all students:");
        for (int i = 0; i < iceMarks.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            for (int mark : iceMarks[i]) {
                System.out.print(mark + " ");
            }
            System.out.println();
        }

        input.close();
    }
}
