/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.antiqueshopapp;

/**
 *
 * @author muano
 */
// LampSold.java
public class LampSold extends ItemSold {
    private boolean isAntique;
    private boolean isOld;

    // Constructor
    public LampSold(int invoiceNumber, String description, double price, boolean isAntique, boolean isOld) {
        super(invoiceNumber, description, price);
        this.isAntique = isAntique;
        this.isOld = isOld;
    }

    // Getter and Setter for isAntique
    public boolean isAntique() {
        return isAntique;
    }

    public void setAntique(boolean isAntique) {
        this.isAntique = isAntique;
    }

    // Getter and Setter for isOld
    public boolean isOld() {
        return isOld;
    }

    public void setOld(boolean isOld) {
        this.isOld = isOld;
    }

    // Override displayInfo to include LampSold fields
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Is Antique: " + isAntique);
        System.out.println("Is Old: " + isOld);
    }
}

