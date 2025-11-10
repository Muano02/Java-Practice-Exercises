/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmarks;

/**
 *
 * @author muano
 */
import java.util.Arrays;
import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int STUDENTS = 20;
        final int MARKS = 5;

        String[] studentNames = new String[STUDENTS];
        int[][] studentMarks = new int[STUDENTS][MARKS];

        // 1️⃣ Input: names and marks
        System.out.println("=== Enter Student Names and 5 Marks Each ===");
        for (int i = 0; i < STUDENTS; i++) {
            System.out.print("\nEnter name for Student " + (i + 1) + ": ");
            studentNames[i] = input.nextLine();

            System.out.println("Enter 5 marks for " + studentNames[i] + ":");
            for (int j = 0; j < MARKS; j++) {
                int mark;
                while (true) {
                    System.out.print("Mark " + (j + 1) + ": ");
                    if (!input.hasNextInt()) {
                        System.out.print("Invalid input. Enter a numeric mark: ");
                        input.next(); // consume invalid input
                        continue;
                    }
                    mark = input.nextInt();
                    if (mark < 0 || mark > 100) {
                        System.out.println("Invalid mark. Must be between 0 and 100.");
                    } else {
                        break;
                    }
                }
                studentMarks[i][j] = mark;
            }
            input.nextLine(); // consume leftover newline

            // Sort marks in ascending order using Arrays.sort()
            Arrays.sort(studentMarks[i]);
        }

        // 2️⃣ Display all entered names
        System.out.println("\n=== List of Students ===");
        for (String name : studentNames) {
            System.out.println(name);
        }

        // 3️⃣ Search for a student (using Arrays.binarySearch)
        // But first, we need to sort the names alphabetically
        String[] sortedNames = Arrays.copyOf(studentNames, studentNames.length);
        Arrays.sort(sortedNames);

        System.out.print("\nEnter a student name to search: ");
        String searchName = input.nextLine();

        int index = Arrays.binarySearch(sortedNames, searchName);

        if (index >= 0) {
            // Get the position of the student in the original unsorted array
            int originalIndex = findOriginalIndex(studentNames, sortedNames[index]);
            System.out.println("\nStudent found: " + sortedNames[index]);
            System.out.println("Marks (sorted ascending): " + Arrays.toString(studentMarks[originalIndex]));
        } else {
            System.out.println("\nStudent not found in the list.");
        }

        input.close();
    }

    // Helper method to map sorted name back to its original index
    public static int findOriginalIndex(String[] names, String target) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }
}
