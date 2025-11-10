/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.course.building;

/**
 *
 * @author muano
 */

public class School extends Building {
    private int classrooms;
    private String gradeLevel;

    public School(double squareFootage, int stories, int classrooms, String gradeLevel) {
        super(squareFootage, stories);
        this.classrooms = classrooms;
        this.gradeLevel = gradeLevel;
    }

    // Getters
    public int getClassrooms() {
        return classrooms;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    // Setters (optional)
    public void setClassrooms(int classrooms) {
        this.classrooms = classrooms;
    }

    public void setGradeLevel(String gradeLevel) {
        this.gradeLevel = gradeLevel;
    }
}

