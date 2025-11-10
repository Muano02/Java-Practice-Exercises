/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityportal;

/**
 *
 * @author muano
 */
public class FirstYear extends Student {

    public FirstYear(String studentNumber) {
        super(studentNumber);
    }

    @Override
//    public void displayAnnouncement() {
//        System.out.println("Welcome, First Year Student!");
//        System.out.println("Orientation week begins on Monday. Don’t miss it!");
//    }
     public void displayAnnouncement() {
        System.out.println("Welcome First Year! Orientation starts next week.");
    }
}

