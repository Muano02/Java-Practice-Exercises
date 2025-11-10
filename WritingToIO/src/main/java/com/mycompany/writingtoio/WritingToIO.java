/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.writingtoio;

/**
 *
 * @author muano
 */
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class WritingToIO {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        int emplNum = 0;
        double salary = 0.0;

        // Validate employee number
        while (true) {
            System.out.print("Enter Employee Number (positive integer): ");
            if (input.hasNextInt()) {
                emplNum = input.nextInt();
                if (emplNum > 0) break;
                else System.out.println("Employee number must be positive.");
            } else {
                System.out.println("Invalid input. Enter a numeric employee number.");
                input.next(); // clear invalid input
            }
        }

        // Validate salary
        while (true) {
            System.out.print("Enter Salary (positive number): ");
            if (input.hasNextDouble()) {
                salary = input.nextDouble();
                if (salary > 0) break;
                else System.out.println("Salary must be greater than 0.");
            } else {
                System.out.println("Invalid input. Enter a numeric salary.");
                input.next(); // clear invalid input
            }
        }

        // Write validated data to file
        PrintWriter writer = new PrintWriter(new FileWriter("SalariesData.txt", true));
        writer.println(emplNum + "," + salary);
        writer.close();

        System.out.println("Data saved successfully!");
        input.close();
    }
}


