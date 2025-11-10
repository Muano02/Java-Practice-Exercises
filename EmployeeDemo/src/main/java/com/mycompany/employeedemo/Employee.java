/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeedemo;

/**
 *
 * @author muano
 */
public class Employee {
    private int employeeNumber;
    private String name;
    private String identityNumber;
    private EmployeeType type; // Enum field

    // Constructor
    public Employee(int employeeNumber, String name, String identityNumber, EmployeeType type) {
        this.employeeNumber = employeeNumber;
        this.name = name;
        this.identityNumber = identityNumber;
        this.type = type;
    }

    // Method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee Number: " + employeeNumber);
        System.out.println("Name: " + name);
        System.out.println("Identity Number: " + identityNumber);
        System.out.println("Employee Type: " + type);
        System.out.println("----------------------------");
    }
}
