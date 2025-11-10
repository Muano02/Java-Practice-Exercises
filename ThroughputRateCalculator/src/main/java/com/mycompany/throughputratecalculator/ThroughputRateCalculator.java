/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.throughputratecalculator;

/**
 *
 * @author muano
 */
public class ThroughputRateCalculator {

    // Method to calculate the throughput rate
    public static double calculateThroughputRate(int graduatesOnTime, int totalStudentsEnrolled) {
        
        // Check if the values are negative
        if (graduatesOnTime < 0 || totalStudentsEnrolled < 0) {
            System.out.println("Error: Graduate numbers and total students cannot be negative.");
            return -1;
        }
        
        // Check if graduatesOnTime exceeds totalStudentsEnrolled
        if (graduatesOnTime > totalStudentsEnrolled) {
            System.out.println("Error: Number of graduates cannot exceed total students enrolled.");
            return -1;
        }
        
        // Special case: If both graduates and total students are zero, return 0% throughput rate
        if (graduatesOnTime == 0 && totalStudentsEnrolled == 0) {
            return 0;
        }
       
        // Calculate the throughput rate
        return (double) graduatesOnTime / totalStudentsEnrolled * 100;
    }

    public static void main(String[] args) {
        // Example data: Modify these values to test different scenarios
        int graduatesOnTime = 1;
        int totalStudentsEnrolled = 10;

        // Call the method to calculate throughput rate
        double throughputRate = calculateThroughputRate(graduatesOnTime, totalStudentsEnrolled);

        // Print the throughput rate if it's valid
        if (throughputRate != -1) {
            System.out.printf("The throughput rate is: %.0f%%\n", throughputRate);
        }
    }
}
