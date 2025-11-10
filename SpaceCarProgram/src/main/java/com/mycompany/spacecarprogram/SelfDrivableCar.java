/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spacecarprogram;

/**
 *
 * @author muano
 */
// Abstract class representing any self-driving car
public abstract class SelfDrivableCar {
    protected String currentLocation;
    protected String destination;

    public SelfDrivableCar(String startLocation) {
        this.currentLocation = startLocation;
    }

    // Abstract methods: must be implemented by subclasses
    public abstract void setLocation(String destination);
    public abstract void drive();

    // Concrete method: shared by all cars
    public void wakeMe() {
        System.out.println(" Passenger sleeping... will wake you up when you arrive!");
    }
}

