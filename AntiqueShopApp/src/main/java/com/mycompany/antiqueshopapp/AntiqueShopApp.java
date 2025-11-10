/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.antiqueshopapp;

/**
 *
 * @author muano
 */
public class AntiqueShopApp {

    public static void main(String[] args) {
        // Create 2 ItemSold objects
        ItemSold item1 = new ItemSold(101, "Vintage Clock", 1500.00);
        ItemSold item2 = new ItemSold(102, "Antique Vase", 2300.50);

        // Create 2 LampSold objects
        LampSold lamp1 = new LampSold(201, "Old Oil Lamp", 750.00, true, true);
        LampSold lamp2 = new LampSold(202, "Retro Table Lamp", 1200.75, false, false);

        // Display information for ItemSold objects
        System.out.println("=== ItemSold Objects ===");
        item1.displayInfo();
        System.out.println();
        item2.displayInfo();
        System.out.println();

        // Display information for LampSold objects
        System.out.println("=== LampSold Objects ===");
        lamp1.displayInfo();
        System.out.println();
        lamp2.displayInfo();
        System.out.println();

        // Demonstrate setters
        item1.setPrice(1600.00);
        lamp1.setOld(false);

        System.out.println("=== Updated Information ===");
        item1.displayInfo();
        System.out.println();
        lamp1.displayInfo();
    }
}
