/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tentcalculator;

/**
 *
 * @author muano
 */
public class TentCalculator {

    public static void main(String[] args) {
        // Create objects of subclasses
        GeometricFigure rectTent = new Rectangle(5, 10);  // height 5, width 10
        GeometricFigure triTent = new Triangle(6, 8);     // height 6, base 8

        // Store them in an array (polymorphism)
        GeometricFigure[] figures = {rectTent, triTent};

        // Calculate area and display details for each figure
        for (GeometricFigure figure : figures) {
            figure.calculateArea();
            figure.display();
        }
    }
}
