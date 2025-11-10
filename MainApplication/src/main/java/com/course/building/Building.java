/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.course.building;

/**
 *
 * @author muano
 */

public class Building {
    private double squareFootage;
    private int stories;

    public Building(double squareFootage, int stories) {
        this.squareFootage = squareFootage;
        this.stories = stories;
    }

    // Getters
    public double getSquareFootage() {
        return squareFootage;
    }

    public int getStories() {
        return stories;
    }

    // Setters
    public void setSquareFootage(double squareFootage) {
        this.squareFootage = squareFootage;
    }

    public void setStories(int stories) {
        this.stories = stories;
    }
}

