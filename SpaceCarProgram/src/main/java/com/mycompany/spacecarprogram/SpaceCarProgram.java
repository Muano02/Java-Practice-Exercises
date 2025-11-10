/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.spacecarprogram;

/**
 *
 * @author muano
 */
public class SpaceCarProgram {

    public static void main(String[] args) {
        // Create a MyVW car starting from Johannesburg
        MyVW myCar = new MyVW("Johannesburg");

        // Set destination, wake passenger, and drive
        myCar.setLocation("Pretoria");
        myCar.wakeMe();
        myCar.drive();
    }
}
