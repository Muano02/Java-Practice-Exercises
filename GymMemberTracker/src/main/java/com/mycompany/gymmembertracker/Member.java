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
// Abstract class representing a gym member
public abstract class Member {

    // Member ID
    private int id;

    // Member name
    private String name;

    // Date when the member joined
    private LocalDate joinDate;

    // Membership expiry date
    private LocalDate expiryDate;

    // Constructor to initialize a member
    public Member(int id, String name, LocalDate joinDate, LocalDate expiryDate) {
        this.id = id;
        this.name = name;
        this.joinDate = joinDate;
        this.expiryDate = expiryDate;
    }

    // Getters for member details
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    // Extend membership by a certain number of months
    public void extendMembership(int months) {
        this.expiryDate = expiryDate.plusMonths(months);
    }

    // Calculate the number of days left until membership expires
    public long daysLeft() {
        return java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    // Abstract method to get member type (Standard or Premium)
    public abstract String getType();

    // Abstract method to get monthly membership fee
    public abstract double getMonthlyFee();
}
