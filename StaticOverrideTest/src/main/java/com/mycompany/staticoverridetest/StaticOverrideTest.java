/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.staticoverridetest;

/**
 *
 * @author muano
 */
public class StaticOverrideTest {

    public static void main(String[] args) {
        Parent.display();
        Child child = new Child();
        child.display(); // ❌ will error if Child.display() exists
    }
}
