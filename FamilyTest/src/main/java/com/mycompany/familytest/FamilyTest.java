/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.familytest;

/**
 *
 * @author muano
 */
public class FamilyTest {

    public static void main(String[] args) {
        // Construct parent object
        Parent parent = new Parent("Alice", 40);
        System.out.println("=== Parent Object ===");
        parent.display();

        // Construct child object
        Child child = new Child("Bob", 12, "Sunshine Elementary");
        System.out.println("\n=== Child Object ===");
        child.display();
    }
}
