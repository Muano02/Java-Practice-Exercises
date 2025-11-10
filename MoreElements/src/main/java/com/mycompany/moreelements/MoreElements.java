/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.moreelements;

/**
 *
 * @author muano
 */
import java.util.Scanner;

public class MoreElements {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array of 10 second-year IT students
        String[] students = {
            "Lerato Mokoena",
            "Sipho Dlamini",
            "Kgomotso Phiri",
            "Palesa Nkosi",
            "Thabo Molefe",
            "Naledi Mthethwa",
            "Tshepiso Rikotso",
            "Neo Kgosi",
            "Linda van der Merwe",
            "Tumi Mokoena"
        };

              System.out.println("Top 10 Second year IT students");

        boolean running = true;
        while (running) {
            try {
                System.out.print("\nPlease enter the position of the student whose name you want displayed (1-10), or 0 to exit: ");
                int position = input.nextInt();

                if (position == 0) {
                    System.out.println("\nExiting program. Goodbye!");
                    running = false;
                    continue;
                }

                // Array index is position - 1
                System.out.println("\nThe name of the student in position number " + position +
                                   " is " + students[position - 1] + ".");

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("\nError: Invalid position entered! Please enter a number between 1 and 10.");
            } catch (Exception e) {
                System.out.println("\nError: Invalid input! Please enter a numeric value.");
                input.next(); // clear invalid input
            } finally {
                System.out.println("You can enter another position or 0 to exit.");
            }
        }

        input.close();
        }
    }


