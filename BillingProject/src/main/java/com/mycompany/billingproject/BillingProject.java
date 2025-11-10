/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.billingproject;

import java.util.Scanner;

/**
 *
 * @author muano
 */
public class BillingProject {

    public static void main(String[] args) {
        
        try (Scanner input = new Scanner(System.in)) {
            
            BookBilling billing = new BookBilling();
            // Welcome message
            System.out.println("=====================================");
            System.out.println("   Welcome to StudyWise Bookshop   ");
            System.out.println("=====================================");

            // Testing method 1 (no parameters)
            System.out.println("\nTotal for One book (with 8% tax): ");
            System.out.println("\nR" + String.format("%.2f", billing.computeBill()));
            System.out.println("\n-------------------------------------\n");

            // Testing method 2 (with quantity)
            int quantity ;
            System.out.print("Enter number of books: ");
            quantity = input.nextInt(); // Directly accept the input without validation
            System.out.println("\nTotal for " + quantity + " books (with 8% tax): ");
            System.out.println("\nR" + String.format("%.2f", billing.computeBill(quantity)));
            System.out.println("\n-------------------------------------\n");

            // Testing method 3 (with quantity and coupon)
            double coupon ;
            System.out.print("Enter coupon amount: ");
            coupon = input.nextDouble(); // Directly accept the input without validation
            System.out.println("\nTotal for " + quantity + " books after coupon and with 8% tax: ");
            System.out.println("\nR" + String.format("%.2f", billing.computeBill(quantity, coupon)));
            System.out.println("\n-------------------------------------\n");

            // Thank you message
            System.out.println("=========================================");
            System.out.println("      Thank you for using StudyWise!      ");
            System.out.println("         Visit us again soon!             ");
            System.out.println("=========================================");
        }
    }
}
