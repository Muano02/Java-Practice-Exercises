/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spacecarprogram;

/**
 *
 * @author muano
 */
// Concrete class representing a specific car model
public class MyVW extends SelfDrivableCar {

    public MyVW(String startLocation) {
        super(startLocation);
    }

    @Override
    public void setLocation(String destination) {
        this.destination = destination;
        System.out.println("Destination set to: " + destination);
    }

    @Override
    public void drive() {
        if (destination == null) {
            System.out.println("Please set a destination first.");
        } else {
            System.out.println("🚗 Driving autonomously from " + currentLocation + " to " + destination + "...");
            currentLocation = destination;
            System.out.println("✅ Arrived at destination: " + currentLocation);
        }
    }
}

