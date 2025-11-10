/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.antiqueshopapp;

/**
 *
 * @author muano
 */
public class ItemSold {
    private int invoiceNumber;
    private String description;
    private double price;

    // Constructor
    public ItemSold(int invoiceNumber, String description, double price) {
        this.invoiceNumber = invoiceNumber;
        this.description = description;
        this.price = price;
    }

    // Getter and Setter for invoiceNumber
    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(int invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    // Getter and Setter for description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter and Setter for price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Invoice Number: " + invoiceNumber);
        System.out.println("Description: " + description);
        System.out.println("Price: R" + price);
    }
    
}
