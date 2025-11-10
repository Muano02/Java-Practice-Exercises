package com.mycompany.roadconstructionapp;

import java.util.Scanner;

/**
 * Entry point for the Road Construction reporting console application.
 */
public class RunApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter the city for road construction: ");
        String city = scanner.nextLine();

        System.out.print("Enter the total road construction for " + city + ": ");
        int total;
        while (true) {
            String input = scanner.nextLine();
            try {
                total = Integer.parseInt(input.trim());
                break;
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid integer for total roads: ");
            }
        }

        RoadConstructionReport report = new RoadConstructionReport(city, total);
        report.printRoadsConstructedReport();

        scanner.close();
    }
}


