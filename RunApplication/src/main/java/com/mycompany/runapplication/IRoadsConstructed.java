package com.mycompany.runapplication;

/**
 * Interface for road construction data Defines the contract for getting city
 * and total roads constructed information
 */
public interface IRoadsConstructed {

    /**
     * @return the city name
     */
    String getCity();

    /**
     * @return the total number of roads constructed
     */
    int getTotalRoadsConstructed();
}
