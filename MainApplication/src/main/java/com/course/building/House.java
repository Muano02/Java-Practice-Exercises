/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.course.building;

/**
 *
 * @author muano
 */

public class House extends Building {
    private int bedrooms;
    private int bathrooms;

    public House(double squareFootage, int stories, int bedrooms, int bathrooms) {
        super(squareFootage, stories);
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
    }

    // Getters
    public int getBedrooms() {
        return bedrooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    // Setters
    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }
}

