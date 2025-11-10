/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityportal;

/**
 *
 * @author muano
 */
public class ThirdYear extends Student {

    public ThirdYear(String studentNumber) {
        super(studentNumber);
    }

//    @Override
//    public void displayAnnouncement() {
//        System.out.println("Hello, Third Year Student!");
//        System.out.println("Prepare for your final projects and graduation requirements.");
//    }
        @Override
    public void displayAnnouncement() {
        System.out.println("Congrats Third Year! Start preparing for your final projects.");
    }
}

