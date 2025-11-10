/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityannoucements;

/**
 *
 * @author muano
 */
public class ThirdYear extends Student {

    public ThirdYear(String studentNumber) {
        super(studentNumber);
    }

    @Override
    public void displayAnnouncement() {
        System.out.println("Third-year student, prepare for final year projects and graduation.");
    }
}
