/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bookcompanyapp;

/**
 *
 * @author muano
 */
// Child class: ChildrensBooks
class ChildrensBooks extends ABCBooks {
    // Override displayAddress to show Children's Books address
    @Override
    public void displayAddress() {
        System.out.println("Children's Books Address: 456 Story Lane, Cityville");
    }
}
