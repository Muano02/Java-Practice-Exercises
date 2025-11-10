/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmarksgui;

/**
 *
 * @author muano
 */
public class Student {
    private String name;
    private int mark;
    private String message; // new field for message/comment

    public Student(String name, int mark, String message) {
        this.name = name;
        this.mark = mark;
        this.message = message;
    }

    public String getName() {
        return name;
    }

    public int getMark() {
        return mark;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "Name: " + name + " | Mark: " + mark + " | Message: " + message;
    }
}

