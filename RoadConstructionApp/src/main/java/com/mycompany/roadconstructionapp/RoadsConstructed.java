package com.mycompany.roadconstructionapp;

/**
 * Abstract base representing roads constructed for a city.
 * Holds the city name and total roads constructed with accessors.
 */
public abstract class RoadsConstructed implements IRoadsConstructed {

    private final String city;
    private final int totalRoadsConstructed;

    /**
     * Constructs a RoadsConstructed instance.
     *
     * @param city the city name
     * @param totalRoadsConstructed the total number of roads constructed
     */
    public RoadsConstructed(String city, int totalRoadsConstructed) {
        this.city = city;
        this.totalRoadsConstructed = totalRoadsConstructed;
    }

    @Override
    public String getCity() {
        return city;
    }

    @Override
    public int getTotalRoadsConstructed() {
        return totalRoadsConstructed;
    }
}


