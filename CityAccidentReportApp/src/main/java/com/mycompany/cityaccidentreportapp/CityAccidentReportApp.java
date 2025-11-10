/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cityaccidentreportapp;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class CityAccidentReportApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Vehicle Accident Report Entry ===");

        System.out.print("Enter vehicle type: ");
        String vehicleType = input.nextLine();

        System.out.print("Enter city: ");
        String city = input.nextLine();

        int totalAccidents = 0;
        while (true) {
            try {
                System.out.print("Enter total number of accidents: ");
                totalAccidents = Integer.parseInt(input.nextLine());
                if (totalAccidents < 0) {
                    System.out.println("Number of accidents cannot be negative. Try again.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }

        // Create report object
        RoadAccidentReport report = new RoadAccidentReport(vehicleType, city, totalAccidents);

        // Print report
        report.printAccidentReport();

        input.close();
    }
}
