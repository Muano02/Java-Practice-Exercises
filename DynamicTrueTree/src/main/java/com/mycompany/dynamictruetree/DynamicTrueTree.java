/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.dynamictruetree;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class DynamicTrueTree {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask user for number of rows
        int rows = 0;
        while (true) {
//            System.out.print("Enter the number of rows for the tree (positive number): ");
            System.out.print("Enter the number of rows for the tree (1-7): ");
            if (input.hasNextInt()) {
                rows = input.nextInt();
                if (rows > 0 && rows <= 7) {
                    break; // valid input
                } else {
//                    System.out.println("⚠ Number of rows must be greater than 0.");
                    System.out.println("⚠ Enter a number between 1 and 7.");
                }
            } else {
                System.out.println("⚠ Invalid input. Enter a number.");
                input.next(); // clear invalid input
            }
        }

        System.out.println(); // blank line before tree

        // Build the tree
        for (int i = 1; i <= rows; i++) {
            // Print leading spaces to center the stars
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // Print stars (1 in first row, 2 in second, ...)
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }

            // Move to next line
            System.out.println();
        }

        // Optional exclamation mark at the bottom
        System.out.println("!");
        input.close();
    }
}
