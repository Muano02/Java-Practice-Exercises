/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.universityannoucements;

/**
 *
 * @author muano
 */
public class UniversityAnnoucements {

    public static void main(String[] args) {
        // Create an array of students (polymorphism)
        Student[] students = new Student[3];

        students[0] = new FirstYear("F001");
        students[1] = new SecondYear("S001");
        students[2] = new ThirdYear("T001");

        // Display student numbers and announcements
        for (Student student : students) {
            System.out.println("Student Number: " + student.getStudentNumber());
            student.displayAnnouncement();
            System.out.println();
        }
    }
}
