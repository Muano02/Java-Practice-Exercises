/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityportal;

/**
 *
 * @author muano
 */
public abstract class Student {
    private String studentNumber;

    // Constructor
    public Student(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    // Getter
    public String getStudentNumber() {
        return studentNumber;
    }

    // Setter
    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    // Abstract method to be implemented by child classes
    public abstract void displayAnnouncement();
}

