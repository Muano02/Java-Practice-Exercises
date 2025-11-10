/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.salaryreport;

/**
 *
 * @author muano
 */
public class SalaryReport {
   public static void main(String[] args) {
        // Declare and populate arrays
        String[] employeeName = {"Bongi", "Tyrone", "Priya", "Joseph", "Jason"};
        int[] departments = {1, 1, 2, 2, 3};
        int[] monthlySalaries = {33000, 25000, 85000, 12000, 50000};

        int i = 0;
        int currentDepartment = departments[0];
        int totalSalary = 0;
        int employeeCount = 0;

        System.out.println("*******************************************************************************");
        System.out.printf("%-13s%-15s%-20s%-10s\n", "DEPARTMENT", "EMPLOYEE", "SALARY (R)", "AVERAGE");
        System.out.println("*******************************************************************************");

        while (i < employeeName.length) {
            if (departments[i] != currentDepartment) {
                // Calculate and print average for previous department (as whole number)
                int average = totalSalary / employeeCount;
                System.out.printf("%48s%d\n", "", average);

                // Reset totals
                totalSalary = 0;
                employeeCount = 0;

                // Update department
                currentDepartment = departments[i];
            }

            // Display department only for first person in department
            if (employeeCount == 0) {
                System.out.printf("%-13d%-15s%-20d\n", currentDepartment, employeeName[i], monthlySalaries[i]);
            } else {
                System.out.printf("%-13s%-15s%-20d\n", "", employeeName[i], monthlySalaries[i]);
            }

            totalSalary += monthlySalaries[i];
            employeeCount++;
            i++;
        }

        // Print average for the last department (as whole number)
        int finalAverage = totalSalary / employeeCount;
        System.out.printf("%48s%d\n", "", finalAverage);
    }
}
