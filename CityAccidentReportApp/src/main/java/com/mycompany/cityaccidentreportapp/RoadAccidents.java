/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cityaccidentreportapp;

/**
 *
 * @author muano
 */
public abstract class RoadAccidents implements IRoadAccidents {
    private String vehicleType;
    private String city;
    private int totalAccidents;

    // Constructor
    public RoadAccidents(String vehicleType, String city, int totalAccidents) {
        this.vehicleType = vehicleType;
        this.city = city;
        this.totalAccidents = totalAccidents;
    }

    // Implementing interface methods
    public String getAccidentVehicleType() {
        return vehicleType;
    }

    public String getCity() {
        return city;
    }

    public int getAccidentTotal() {
        return totalAccidents;
    }

    // Abstract method for printing the report
    public abstract void printAccidentReport();
}
