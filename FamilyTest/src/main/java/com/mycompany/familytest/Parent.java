/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.familytest;

/**
 *
 * @author muano
 */
public class Parent {

    protected String name;
    protected int age;

    // Constructor with 2 parameters
    public Parent(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Display method
    public void display() {
        System.out.println("Parent Name: " + name);
        System.out.println("Parent Age: " + age);
    }
}
