/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mainapplication;

/**
 *
 * @author muano
 */
import com.course.building.House;
import com.course.building.School;
import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
//        House myHouse = new House(2500, 2, 4, 3);
//        System.out.println("House details:");
//        System.out.println("Square Footage: " + myHouse.getSquareFootage());
//        System.out.println("Stories: " + myHouse.getStories());
//        System.out.println("Bedrooms: " + myHouse.getBedrooms());
//        System.out.println("Bathrooms: " + myHouse.getBathrooms());
//        System.out.println();
//
//        School mySchool = new School(10000, 3, 20, "Grade 1-12");
//        System.out.println("School details:");
//        System.out.println("Square Footage: " + mySchool.getSquareFootage());
//        System.out.println("Stories: " + mySchool.getStories());
//        System.out.println("Classrooms: " + mySchool.getClassrooms());
//        System.out.println("Grade Level: " + mySchool.getGradeLevel());

Scanner input = new Scanner(System.in);

        // --- House input ---
        System.out.println("Enter details for the House:");
        System.out.print("Square Footage: ");
        double houseSquareFootage = input.nextDouble();
        System.out.print("Stories: ");
        int houseStories = input.nextInt();
        System.out.print("Number of Bedrooms: ");
        int bedrooms = input.nextInt();
        System.out.print("Number of Bathrooms: ");
        int bathrooms = input.nextInt();

        House myHouse = new House(houseSquareFootage, houseStories, bedrooms, bathrooms);

        System.out.println("\nHouse details:");
        System.out.println("Square Footage: " + myHouse.getSquareFootage());
        System.out.println("Stories: " + myHouse.getStories());
        System.out.println("Bedrooms: " + myHouse.getBedrooms());
        System.out.println("Bathrooms: " + myHouse.getBathrooms());

        // --- School input ---
        System.out.println("\nEnter details for the School:");
        System.out.print("Square Footage: ");
        double schoolSquareFootage = input.nextDouble();
        System.out.print("Stories: ");
        int schoolStories = input.nextInt();
        System.out.print("Number of Classrooms: ");
        int classrooms = input.nextInt();
        input.nextLine(); // consume leftover newline
        System.out.print("Grade Level: ");
        String gradeLevel = input.nextLine();

        School mySchool = new School(schoolSquareFootage, schoolStories, classrooms, gradeLevel);

        System.out.println("\nSchool details:");
        System.out.println("Square Footage: " + mySchool.getSquareFootage());
        System.out.println("Stories: " + mySchool.getStories());
        System.out.println("Classrooms: " + mySchool.getClassrooms());
        System.out.println("Grade Level: " + mySchool.getGradeLevel());

        input.close();
    }
}
