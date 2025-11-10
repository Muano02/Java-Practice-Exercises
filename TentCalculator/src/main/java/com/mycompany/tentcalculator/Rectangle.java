/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tentcalculator;

/**
 *
 * @author muano
 */
public class Rectangle extends GeometricFigure {

    public Rectangle(double height, double width) {
        super(height, width, "Rectangle");
    }

    @Override
    public void calculateArea() {
        area = height * width;
    }
}
