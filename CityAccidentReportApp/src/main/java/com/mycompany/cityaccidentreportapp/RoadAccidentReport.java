/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cityaccidentreportapp;

/**
 *
 * @author muano
 */
public class RoadAccidentReport extends RoadAccidents {

    // Constructor
    public RoadAccidentReport(String vehicleType, String city, int totalAccidents) {
        super(vehicleType, city, totalAccidents);
    }

    // Override and implement abstract method
    @Override
    public void printAccidentReport() {
        System.out.println("\n========= VEHICLE ACCIDENT REPORT =========");
        System.out.println("Vehicle Type: " + getAccidentVehicleType());
        System.out.println("City: " + getCity());
        System.out.println("Number of Accidents: " + getAccidentTotal());
        System.out.println("==========================================");
    }
}

