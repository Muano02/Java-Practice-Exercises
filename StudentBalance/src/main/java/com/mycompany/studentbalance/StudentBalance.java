/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentbalance;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class StudentBalance {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array of 6 error messages
        String[] errorMessages = {
            "Student number is not numeric.",
            "Student number is less than 10000.",
            "Student number is greater than 29999.",
            "Balance owing is not numeric.",
            "Balance owing is less than R4.00.",
            "Balance owing is greater than R50 000.00."
        };

        while (true) {
            try {
                // Prompt for student number
                System.out.print("Enter student number (or 0 to exit): ");
                String studentNumberStr = input.nextLine();
                if (studentNumberStr.equals("0")) break;

                int studentNumber;
                try {
                    studentNumber = Integer.parseInt(studentNumberStr);
                } catch (NumberFormatException e) {
                    throw new StudentException(errorMessages[0]);
                }

                if (studentNumber < 10000) throw new StudentException(errorMessages[1]);
                if (studentNumber > 29999) throw new StudentException(errorMessages[2]);

                // Prompt for balance owing
                System.out.print("Enter balance owing (R): ");
                String balanceStr = input.nextLine();

                double balance;
                try {
                    balance = Double.parseDouble(balanceStr);
                } catch (NumberFormatException e) {
                    throw new StudentException(errorMessages[3]);
                }

                if (balance < 4.00) throw new StudentException(errorMessages[4]);
                if (balance > 50000.00) throw new StudentException(errorMessages[5]);

                // If all validations pass
                System.out.println("Valid student data.\n");

            } catch (StudentException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }

        input.close();
        System.out.println("Program terminated.");
    }
}
