/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bookcompanyapp;

/**
 *
 * @author muano
 */
public class BookCompanyApp {

    public static void main(String[] args) {
        // Create object of parent class
        ABCBooks abc = new ABCBooks();
        System.out.println("Parent Class Output:");
        abc.displayAddress();  // prints ABC Books address
        System.out.println();

        // Create object of child class
        ChildrensBooks children = new ChildrensBooks();
        System.out.println("Child Class Output:");
        children.displayAddress();  // prints Children's Books address
        System.out.println();

        // Demonstrate polymorphism: parent reference, child object
        ABCBooks poly = new ChildrensBooks();
        System.out.println("Polymorphism Example:");
        poly.displayAddress();  // still prints Children's Books address due to overriding
    }
}
