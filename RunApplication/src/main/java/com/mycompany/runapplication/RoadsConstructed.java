package com.mycompany.runapplication;

/**
 * Abstract class for road construction data
 * Contains variables to store city and total number of roads constructed
 * Implements the IRoadsConstructed interface
 */
public abstract class RoadsConstructed implements IRoadsConstructed {
    
    // Variables to store city and total number of roads constructed
    private String city;
    private int totalRoadsConstructed;
    
    /**
     * Constructor that accepts city and number of roads constructed as parameters
     * @param city the city name
     * @param totalRoadsConstructed the total number of roads constructed
     */
    public RoadsConstructed(String city, int totalRoadsConstructed) {
        this.city = city;
        this.totalRoadsConstructed = totalRoadsConstructed;
    }
    
    /**
     * Gets the city name
     * @return the city name
     */
    @Override
    public String getCity() {
        return city;
    }
    
    /**
     * Gets the total number of roads constructed
     * @return the total number of roads constructed
     */
    @Override
    public int getTotalRoadsConstructed() {
        return totalRoadsConstructed;
    }
}
