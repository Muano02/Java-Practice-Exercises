/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.billingproject;

/**
 *
 * @author muano
*/
public class BookBilling {
    
    double BOOK_PRICE = 14.99;
    // 8% tax
    double TAX_RATE = 0.08; 

    // Method 1: No parameters (one book with tax)
    public double computeBill() {
        double taxAmount = BOOK_PRICE * TAX_RATE; 
        return BOOK_PRICE + taxAmount;
    }

    // Method 2: One parameter (quantity)
    public double computeBill(int quantity) {
        double totalBeforeTax = BOOK_PRICE * quantity;
        double taxAmount = totalBeforeTax * TAX_RATE;
        return totalBeforeTax + taxAmount;
    }

    // Method 3: Two parameters (quantity and coupon)
    public double computeBill(int quantity, double coupon) {
        double totalBeforeTax = (BOOK_PRICE * quantity) - coupon;
        double taxAmount = totalBeforeTax * TAX_RATE;
        return totalBeforeTax + taxAmount;
    }
    
}
