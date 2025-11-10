package com.mycompany.roadconstructionapp;

/**
 * Concrete report for roads constructed.
 */
public class RoadConstructionReport extends RoadsConstructed {

    /**
     * Constructs a report with the provided city and total roads constructed.
     *
     * @param city the city name
     * @param totalRoadsConstructed the total number of roads constructed
     */
    public RoadConstructionReport(String city, int totalRoadsConstructed) {
        super(city, totalRoadsConstructed);
    }

    /**
     * Prints the formatted roads constructed report to standard output.
     */
    public void printRoadsConstructedReport() {
        System.out.println();
        System.out.println("ROAD CONSTRUCTION REPORT");
        System.out.println("*****************************************");
        System.out.println("CITY: " + getCity());
        System.out.println("ROADS CONSTRUCTED: " + getTotalRoadsConstructed());
        System.out.println("***************************************");
        System.out.println();
    }
}


