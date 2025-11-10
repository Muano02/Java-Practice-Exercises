/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.raggedsales;

/**
 *
 * @author muano
 */
public class RaggedSales {

    public static void main(String[] args) {
        // Declare ragged array for 4 salesmen
        int[][] sales = new int[4][];

        // Initialize rows with different number of sales
        sales[0] = new int[5];
        sales[1] = new int[2];
        sales[2] = new int[8];
        sales[3] = new int[4];

        // Example: assign some sales amounts
        sales[0][0] = 100; // first salesman, first sale
        sales[1][1] = 150; // second salesman, second sale

        // Display number of sales per salesman
        for (int i = 0; i < sales.length; i++) {
            System.out.println("Salesman " + (i + 1) + " has " + sales[i].length + " sales.");
        }
    }
}
