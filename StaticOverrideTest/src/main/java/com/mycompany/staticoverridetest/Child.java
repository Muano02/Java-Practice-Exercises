/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.staticoverridetest;

/**
 *
 * @author muano
 */
public class Child extends Parent {
    public void display() { // ❌ will cause error
        System.out.println("Child non-static method");
    }
}
