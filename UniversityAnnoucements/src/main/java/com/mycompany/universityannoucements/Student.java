/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityannoucements;

/**
 *
 * @author muano
 */
// Abstract class for all students
public abstract class Student {
    private String studentNumber;

    // Constructor
    public Student(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    // Getter and Setter
    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    // Abstract method for announcements
    public abstract void displayAnnouncement();
}

