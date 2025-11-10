package com.mycompany.runapplication;

/**
 * Subclass that extends RoadsConstructed class
 */
public class RoadConstructionReport extends RoadsConstructed {

    /**
     * Constructor that accepts city and total number of roads constructed as
     * @param city the city name
     * @param totalRoadsConstructed the total number of roads constructed
     */
    public RoadConstructionReport(String city, int totalRoadsConstructed) {
        super(city, totalRoadsConstructed);
    }

    /**
     * Prints the road construction report inside a formatted border box.
     * @param boxWidth the width of the border box
     */
    public void printRoadsConstructedReport(int boxWidth) {
        System.out.printf("│ CITY: %-" + (boxWidth - 8) + "s │%n", getCity());
        System.out.printf("│ ROADS CONSTRUCTED: %-" + (boxWidth - 21) + "d │%n", getTotalRoadsConstructed());
    }
}
