/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.familytest;

/**
 *
 * @author muano
 */
public class Child extends Parent {

    private String school;

    // Constructor with 3 parameters (calls parent constructor for 2)
    public Child(String name, int age, String school) {
        super(name, age); // Call parent constructor
        this.school = school;
    }

    // Display method
    @Override
    public void display() {
        super.display(); // Call parent display method
        System.out.println("Child School: " + school);
    }
}
