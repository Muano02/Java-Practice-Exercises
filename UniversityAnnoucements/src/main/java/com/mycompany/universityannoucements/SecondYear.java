/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universityannoucements;

/**
 *
 * @author muano
 */
public class SecondYear extends Student {

    public SecondYear(String studentNumber) {
        super(studentNumber);
    }

    @Override
    public void displayAnnouncement() {
        System.out.println("Second-year student, remember to register for your electives!");
    }
}

