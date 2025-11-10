/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrayoutput;

/**
 *
 * @author muano
 */
public class ArrayOutput {

    public static void main(String[] args) {
         // 2D array
        int[][] myNums = {
            {24, 16, 89},
            {15, 11, 82},
            {22, 70, 45},
            {37, 62, 5}
        };

        // Nested loop to print the array
        System.out.println("The elements of the array are:");
        for (int i = 0; i < myNums.length; i++) {             // loop through rows
            for (int j = 0; j < myNums[i].length; j++) {      // loop through columns
                System.out.print(myNums[i][j] + "\t");        // tab for spacing
            }
            System.out.println(); // new line after each row
        }
    }
}
