/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityportal;

/**
 *
 * @author muano
 */
public class SecondYear extends Student {

    public SecondYear(String studentNumber) {
        super(studentNumber);
    }

    @Override
//    public void displayAnnouncement() {
//        System.out.println("Welcome back, Second Year Student!");
//        System.out.println("Make sure to register for your elective modules this week.");
//    }
      public void displayAnnouncement() {
        System.out.println("Hello Second Year! Remember to register for your electives.");
    }
}
