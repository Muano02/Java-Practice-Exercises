/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.startree;

/**
 *
 * @author muano
 */
public class StarTree {

    public static void main(String[] args) {
        int rows = 7; // total rows for the tree

        // Outer loop for each row
        for (int i = 1; i <= rows; i++) {

            // Print leading spaces (columns before stars)
            for (int s = 1; s <= rows - i; s++) {
                System.out.print(" ");
            }

            // Create an array for stars to use .length
            char[] stars = new char[i]; // row 1 -> 1 star, row 2 -> 2 stars, etc.

            // Print stars using the array length
            for (int k = 0; k < stars.length; k++) {
                System.out.print("*"); // only ONE '*' per print statement
            }

            // Move to next line
            System.out.println();
        }

        // Optional exclamation mark
        System.out.println("!");
    }
}
