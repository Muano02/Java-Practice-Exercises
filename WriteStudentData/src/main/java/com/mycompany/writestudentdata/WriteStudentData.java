/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.writestudentdata;

/**
 *
 * @author muano
 */
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class WriteStudentData {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        long studentNumber = 0;

        // Validate student number: must be positive and 9 digits
        while (true) {
            System.out.print("Enter Student Number (9 digits): ");
            if (input.hasNextLong()) {
                studentNumber = input.nextLong();
                if (studentNumber >= 100000000 && studentNumber <= 999999999) {
                    break;
                } else {
                    System.out.println("Student number must be 9 digits.");
                }
            } else {
                System.out.println("Invalid input. Enter numeric student number.");
                input.next(); // clear invalid input
            }
        }

        int[] marks = new int[4];

        // Validate marks: must be numeric between 0 and 100
        for (int i = 0; i < 4; i++) {
            while (true) {
                System.out.print("Enter Mark " + (i + 1) + " (0-100): ");
                if (input.hasNextInt()) {
                    marks[i] = input.nextInt();
                    if (marks[i] >= 0 && marks[i] <= 100) {
                        break;
                    } else {
                        System.out.println("Mark must be between 0 and 100.");
                    }
                } else {
                    System.out.println("Invalid input. Enter numeric mark.");
                    input.next(); // clear invalid input
                }
            }
        }

        // Write validated data to file
        PrintWriter writer = new PrintWriter(new FileWriter("StudentData.txt", true));
        writer.println(studentNumber + "," + marks[0] + "," + marks[1] + "," + marks[2] + "," + marks[3]);
        writer.close();

        System.out.println("Student data saved successfully!");
        input.close();
    }
}
 
