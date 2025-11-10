/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.readingfromio;

/**
 *
 * @author muano
 */
//import java.io.File;
//import java.util.Scanner;
//
//public class ReadingFromIO {
//    public static void main(String[] args) throws Exception {
//        File file = new File("SalariesData.txt");
//        Scanner fileScanner = new Scanner(file);
//
//        System.out.println("Employee Number | Salary");
//        System.out.println("------------------------");
//
//        while (fileScanner.hasNextLine()) {
//            String line = fileScanner.nextLine();
//            String[] parts = line.split(",");
//
//            // Validate parts length
//            if (parts.length != 2) {
//                System.out.println("Invalid data in file: " + line);
//                continue;
//            }
//
//            // Validate numeric conversion
//            if (parts[0].matches("\\d+") && parts[1].matches("\\d+(\\.\\d+)?")) {
//                int emplNum = Integer.parseInt(parts[0]);
//                double salary = Double.parseDouble(parts[1]);
//                System.out.printf("%14d | %.2f\n", emplNum, salary);
//            } else {
//                System.out.println("Invalid numeric data in file: " + line);
//            }
//        }
//
//        fileScanner.close();
//    }
//}

import java.io.File;
import java.util.Scanner;

public class ReadingFromIO {
    public static void main(String[] args) throws Exception {
        File file = new File("SalariesData.txt");
        Scanner fileScanner = new Scanner(file);

        System.out.println("Employee Number | Salary");
        System.out.println("------------------------");

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            String[] parts = line.split(",");
            int emplNum = Integer.parseInt(parts[0]);
            double salary = Double.parseDouble(parts[1]);

            System.out.printf("%14d | %.2f\n", emplNum, salary);
        }

        fileScanner.close();
    }
}


