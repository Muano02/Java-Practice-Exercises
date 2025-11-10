/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmarksgui;

/**
 *
 * @author muano
 */
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Get highest mark student
    public Student getHighestMarkStudent() {
        if (students.isEmpty()) {
            return null;
        }

        Student topStudent = students.get(0);
        for (Student s : students) {
            if (s.getMark() > topStudent.getMark()) {
                topStudent = s;
            }
        }
        return topStudent;
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public boolean hasStudents() {
        return !students.isEmpty();
    }
}
