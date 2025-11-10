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

// Represents a Premium gym member
public class PremiumMember extends Member {

    // Fixed monthly fee for Premium members
    private static final double MONTHLY_FEE = 500;

    // Constructor: sets ID, name, join date, and expiry date (12 months from join date)
    public PremiumMember(int id, String name, LocalDate joinDate) {
        super(id, name, joinDate, joinDate.plusMonths(12));
    }

    // Return membership type
    @Override
    public String getType() {
        return "Premium";
    }

    // Return monthly membership fee
    @Override
    public double getMonthlyFee() {
        return MONTHLY_FEE;
    }
}
