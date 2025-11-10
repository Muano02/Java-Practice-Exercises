/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymmembertracker;

import java.time.LocalDate;

/**
 *
 * @author muano
 */

// Represents a Standard gym member
public class StandardMember extends Member {

    // Fixed monthly fee for Standard members
    private static final double MONTHLY_FEE = 300;

    // Constructor: sets ID, name, join date, and expiry date (3 months from join date)
    public StandardMember(int id, String name, LocalDate joinDate) {
        super(id, name, joinDate, joinDate.plusMonths(3));
    }

    // Return membership type
    @Override
    public String getType() {
        return "Standard";
    }

    // Return monthly membership fee
    @Override
    public double getMonthlyFee() {
        return MONTHLY_FEE;
    }
}
