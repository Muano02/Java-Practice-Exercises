/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.employeedemo;

/**
 *
 * @author muano
 */
public class EmployeeDemo {

    public static void main(String[] args) {

//        // Creating employee objects
//        Employee emp1 = new Employee(101, "Alice Smith", "9001015001087", EmployeeType.FIXED);
//        Employee emp2 = new Employee(102, "Bob Johnson", "8802026002085", EmployeeType.PERMANENT);
//        Employee emp3 = new Employee(103, "Charlie Brown", "9503037003086", EmployeeType.TEMPORARY);
//
//        // Displaying employee details
//        emp1.displayEmployeeDetails();
//        emp2.displayEmployeeDetails();
//        emp3.displayEmployeeDetails();

        // Create an array to store Employee objects
        Employee[] employees = new Employee[3];

        // Add employees to the array
        employees[0] = new Employee(101, "Alice Smith", "9001015001087", EmployeeType.FIXED);
        employees[1] = new Employee(102, "Bob Johnson", "8802026002085", EmployeeType.PERMANENT);
        employees[2] = new Employee(103, "Charlie Brown", "9503037003086", EmployeeType.TEMPORARY);

        // Loop through the array and display employee details
        for (Employee emp : employees) {
            emp.displayEmployeeDetails();
        }
    }
}
