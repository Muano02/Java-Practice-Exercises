/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.readstudentdata;

/**
 *
 * @author muano
 */
import java.io.File;
import java.util.Scanner;

public class ReadStudentData {
    public static void main(String[] args) throws Exception {
        File file = new File("StudentData.txt");
        if (!file.exists()) {
            System.out.println("No data file found.");
            return;
        }

        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            String[] parts = line.split(",");

            // Validate correct number of parts
            if (parts.length != 5) {
                System.out.println("Invalid data in file: " + line);
                continue;
            }

            // Validate student number
            if (!parts[0].matches("\\d{9}")) {
                System.out.println("Invalid student number in file: " + parts[0]);
                continue;
            }

            long studentNumber = Long.parseLong(parts[0]);
            int[] marks = new int[4];
            boolean validMarks = true;

            // Validate each mark
            for (int i = 0; i < 4; i++) {
                if (parts[i + 1].matches("\\d+")) {
                    marks[i] = Integer.parseInt(parts[i + 1]);
                    if (marks[i] < 0 || marks[i] > 100) {
                        validMarks = false;
                        break;
                    }
                } else {
                    validMarks = false;
                    break;
                }
            }

            if (!validMarks) {
                System.out.println("Invalid marks in file for student " + studentNumber);
                continue;
            }

            // Display student data
            System.out.println("\nStudent Number – " + studentNumber);
            for (int i = 0; i < 4; i++) {
                System.out.print("Mark " + (i + 1) + " – " + marks[i] + " ");
            }
            System.out.println();
        }

        fileScanner.close();
    }
}
