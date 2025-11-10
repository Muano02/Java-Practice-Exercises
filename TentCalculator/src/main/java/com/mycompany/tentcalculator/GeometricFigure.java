/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tentcalculator;

/**
 *
 * @author muano
 */
public abstract class GeometricFigure {
    protected double height;
    protected double width;
    protected String figureType;
    protected double area;

    // Constructor
    public GeometricFigure(double height, double width, String figureType) {
        this.height = height;
        this.width = width;
        this.figureType = figureType;
    }

    // Abstract method to calculate area
    public abstract void calculateArea();

    // Getter for area
    public double getArea() {
        return area;
    }

    // Display method
    public void display() {
        System.out.println("Figure Type: " + figureType);
        System.out.println("Height: " + height + ", Width: " + width);
        System.out.println("Area: " + area);
        System.out.println();
    }
}

