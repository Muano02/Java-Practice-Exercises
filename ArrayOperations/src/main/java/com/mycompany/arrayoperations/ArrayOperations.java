/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrayoperations;

import java.util.Scanner;

/**
 *
 * @author muano
 */
public class ArrayOperations {

  
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] num = new int[5];

        // Input values
        System.out.println("Enter 5 values in ascending order:");
        for (int i = 0; i < num.length; i++) {
            System.out.print("Enter value " + (i + 1) + ": ");
            num[i] = input.nextInt();
        }

        // Call methods
        findMax(num);
        findMin(num);
        calculateAverage(num);
        reverseArray(num);
    }

    // Method to find and display the maximum value
    public static void findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Maximum value is: " + max);
    }

    // Method to find and display the minimum value
    public static void findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Minimum value is: " + min);
    }

    // Method to calculate and display the average
    public static void calculateAverage(int[] arr) {
        int sum = 0;
        for (int value : arr) {
            sum += value;
        }
        double average = (double) sum / arr.length;
        System.out.println("Average value is: " + average);
    }

    // Method to display the array in reverse order
    public static void reverseArray(int[] arr) {
        System.out.println("Array in reverse order:");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}
