/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rainfalltable;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class RainfallTable {

 public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int TOWNS = 3;
        final int MONTHS = 12;
        String[] monthNames = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                               "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        double[][] rainfall = new double[TOWNS][MONTHS];

        // Input rainfall data safely
        System.out.println("Enter average monthly rainfall (in mm) for each town:");
        for (int town = 0; town < TOWNS; town++) {
            System.out.println("\nTown " + (town + 1) + ":");
            for (int month = 0; month < MONTHS; month++) {
                rainfall[town][month] = getValidRainfall(input, monthNames[month]);
            }
        }

        // Calculate totals and averages
        double[] totalAnnual = calculateAnnualRainfall(rainfall);
        double[] avgMonthly = calculateAverageMonthlyRainfall(rainfall);

        // Display table
        displayRainfallTable(rainfall, totalAnnual, avgMonthly, monthNames);

        input.close();
    }

    // ✅ Method to safely get valid rainfall input
    public static double getValidRainfall(Scanner input, String month) {
        double value = -1;
        while (true) {
            System.out.print(month + ": ");
            if (input.hasNextDouble()) {
                value = input.nextDouble();
                if (value < 0) {
                    System.out.println("Rainfall cannot be negative. Please enter a positive number.");
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                input.next(); // clear invalid token
            }
        }
        return value;
    }

    // Method to calculate total annual rainfall per town
    public static double[] calculateAnnualRainfall(double[][] data) {
        double[] totals = new double[data.length];
        for (int town = 0; town < data.length; town++) {
            double sum = 0;
            for (int month = 0; month < data[town].length; month++) {
                sum += data[town][month];
            }
            totals[town] = sum;
        }
        return totals;
    }

    // Method to calculate average monthly rainfall across towns
    public static double[] calculateAverageMonthlyRainfall(double[][] data) {
        double[] averages = new double[data[0].length];
        for (int month = 0; month < data[0].length; month++) {
            double sum = 0;
            for (int town = 0; town < data.length; town++) {
                sum += data[town][month];
            }
            averages[month] = sum / data.length;
        }
        return averages;
    }

    // Display formatted table
    public static void displayRainfallTable(double[][] data, double[] totals, double[] averages, String[] months) {
        System.out.println("\n-------------------------------------------------------------------------------------------");
        System.out.printf("%-6s", "Town");
        for (String month : months) {
            System.out.printf("%8s", month);
        }
        System.out.printf("%12s%n", "TOTAL (mm)");
        System.out.println("-------------------------------------------------------------------------------------------");

        // Display rainfall per town and total
        for (int town = 0; town < data.length; town++) {
            System.out.printf("%-6d", (town + 1));
            for (int month = 0; month < data[town].length; month++) {
                System.out.printf("%8.1f", data[town][month]);
            }
            System.out.printf("%12.1f%n", totals[town]);
        }

        // Display average row
        System.out.printf("%-6s", "AVG");
        for (double avg : averages) {
            System.out.printf("%8.1f", avg);
        }
        System.out.println();
        System.out.println("-------------------------------------------------------------------------------------------");
    }
}


        

