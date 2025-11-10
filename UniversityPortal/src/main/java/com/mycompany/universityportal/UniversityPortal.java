/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.universityportal;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class UniversityPortal {

    public static void main(String[] args) {
//        // Create one object for each class
//        Student firstYear = new FirstYear("F001");
//        Student secondYear = new SecondYear("S001");
//        Student thirdYear = new ThirdYear("T001");
//
//        // Display announcements
//        System.out.println("=== Student Announcements ===\n");
//
//        System.out.println("Student Number: " + firstYear.getStudentNumber());
//        firstYear.displayAnnouncement();
//        System.out.println();
//
//        System.out.println("Student Number: " + secondYear.getStudentNumber());
//        secondYear.displayAnnouncement();
//        System.out.println();
//
//        System.out.println("Student Number: " + thirdYear.getStudentNumber());
//        thirdYear.displayAnnouncement();
//    }
     Scanner input = new Scanner(System.in);

        // Ask user for student number
        System.out.print("Enter student number: ");
        String studentNum = input.nextLine();

        // Ask which year
        System.out.print("Enter your study year (1, 2, or 3): ");
        int year = input.nextInt();

        Student student = null;

        switch (year) {
            case 1:
                student = new FirstYear(studentNum);
                break;
            case 2:
                student = new SecondYear(studentNum);
                break;
            case 3:
                student = new ThirdYear(studentNum);
                break;
            default:
                System.out.println("Invalid year entered.");
                System.exit(0);
        }

        System.out.println("\nStudent Number: " + student.getStudentNumber());
        student.displayAnnouncement();

        // Example of using setter:
        input.nextLine(); // consume newline
        System.out.print("\nWould you like to update your student number? (y/n): ");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter new student number: ");
            String newNum = input.nextLine();
            student.setStudentNumber(newNum);
            System.out.println("Updated Student Number: " + student.getStudentNumber());
        }

        input.close();
    }
}
