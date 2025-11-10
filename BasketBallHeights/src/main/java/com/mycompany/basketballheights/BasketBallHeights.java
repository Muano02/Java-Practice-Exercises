/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.basketballheights;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class BasketBallHeights {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numPlayers = 0;

        // Get a valid number of players
        while (true) {
            System.out.print("Enter the number of team members: ");
            if (input.hasNextInt()) {
                numPlayers = input.nextInt();
                if (numPlayers > 0) {
                    break; // valid input
                } else {
                    System.out.println("⚠ Please enter a positive number greater than 0.");
                }
            } else {
                System.out.println("⚠ Invalid input. Please enter a whole number.");
                input.next(); // clear invalid input
            }
        }

        double[] heights = new double[numPlayers];

        // Get valid heights for each player
        for (int i = 0; i < numPlayers; i++) {
            while (true) {
                System.out.print("Enter height of player " + (i + 1) + " in meters (e.g., 1.85): ");
                if (input.hasNextDouble()) {
                    double height = input.nextDouble();
                    if (height >= 1.0 && height <= 3.0) {
                        heights[i] = height;
                        break;
                    } else {
                        System.out.println("⚠ Height must be between 1.0 m and 3.0 m. Try again.");
                    }
                } else {
                    System.out.println("⚠ Invalid input. Please enter a numeric height (e.g., 1.85).");
                    input.next(); // clear invalid input
                }
            }
        }

        // Bubble Sort (Descending Order)
        for (int i = 0; i < numPlayers - 1; i++) {
            for (int j = 0; j < numPlayers - i - 1; j++) {
                if (heights[j] < heights[j + 1]) { // swap if next is larger
                    double temp = heights[j];
                    heights[j] = heights[j + 1];
                    heights[j + 1] = temp;
                }
            }
        }

        // Display sorted heights
        System.out.println("\n🏀 Heights of team members in descending order:");
        for (double height : heights) {
            System.out.println(height + " m");
        }

        input.close();
    }
}
