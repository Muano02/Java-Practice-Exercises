/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.namecollector;

/**
 *
 * @author muano
 */
import java.util.ArrayList;
import java.util.Scanner;

public class NameCollector {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        System.out.println("=== Enter Names (single-word, letters only) ===");
        boolean moreNames = true;

        while (moreNames) {
            String name;
            while (true) {
                System.out.print("Enter a name: ");
                name = input.next();

                // Validate: only letters, no spaces, no numbers
                if (name.matches("[a-zA-Z]+")) {
                    break; // valid name
                } else {
                    System.out.println("Invalid input! Enter letters only, no numbers or symbols.");
                }
            }

            names.add(name);  // Add valid name to the list

            System.out.print("Do you want to enter another name? (yes/no): ");
            String response = input.next();
            if (!response.equalsIgnoreCase("yes")) {
                moreNames = false;
            }
        }

        // Display all entered names
        System.out.println("\n=== Names Entered ===");
        for (String n : names) {
            System.out.println(n);
        }

        input.close();
    }
}
