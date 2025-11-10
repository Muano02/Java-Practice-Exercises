/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.raggedsalesvalidated;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class RaggedSalesValidated {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declare ragged array for 4 salesmen
        int[][] sales = new int[4][];
        sales[0] = new int[5];  // first salesman has 5 sales
        sales[1] = new int[2];  // second salesman has 2 sales
        sales[2] = new int[8];  // third salesman has 8 sales
        sales[3] = new int[4];  // fourth salesman has 4 sales

        // Input sales for each salesman with validation
        for (int i = 0; i < sales.length; i++) {
            System.out.println("Enter sales for Salesman " + (i + 1) + ":");
            for (int j = 0; j < sales[i].length; j++) {
                while (true) { // keep asking until valid input
                    System.out.print("Sale " + (j + 1) + ": ");
                    if (input.hasNextInt()) {
                        int value = input.nextInt();
                        if (value >= 0) { // validate non-negative sales
                            sales[i][j] = value;
                            break; // valid input, exit loop
                        } else {
                            System.out.println("⚠ Sale must be 0 or greater. Try again.");
                        }
                    } else {
                        System.out.println("⚠ Invalid input. Enter a numeric value.");
                        input.next(); // clear invalid input
                    }
                }
            }
        }

        // Display all sales
        System.out.println("\nAll sales:");
        for (int i = 0; i < sales.length; i++) {
            System.out.print("Salesman " + (i + 1) + ": ");
            for (int s : sales[i]) {
                System.out.print(s + " ");
            }
            System.out.println();
        }

        input.close();
    }
}
