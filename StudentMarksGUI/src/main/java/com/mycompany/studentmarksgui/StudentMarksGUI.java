/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmarksgui;

/**
 *
 * @author muano
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentMarksGUI extends JFrame {
    private JTextField nameField, markField;
    private JTextArea messageArea; // new text area for message
    private JButton saveButton, showHighestButton, showAllButton;

    private StudentManager studentManager;

    public StudentMarksGUI() {
        studentManager = new StudentManager();

        setTitle("Student Marks Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLayout(new BorderLayout(10, 10));

        // ===== Input Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Mark:"));
        markField = new JTextField();
        inputPanel.add(markField);

        inputPanel.add(new JLabel("Message:"));
        messageArea = new JTextArea(3, 20);
        JScrollPane messageScroll = new JScrollPane(messageArea);
        inputPanel.add(messageScroll);

        // ===== Buttons Panel =====
        JPanel buttonPanel = new JPanel();
        saveButton = new JButton("Save Student");
        showHighestButton = new JButton("Show Highest Mark Student");
        showAllButton = new JButton("Show All Students");

        buttonPanel.add(saveButton);
        buttonPanel.add(showHighestButton);
        buttonPanel.add(showAllButton);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // ===== Button Actions =====
        saveButton.addActionListener(e -> saveStudent());
        showHighestButton.addActionListener(e -> showHighestStudentPopup());
        showAllButton.addActionListener(e -> showAllStudentsPopup());
    }

    private void saveStudent() {
        String name = nameField.getText().trim();
        String markText = markField.getText().trim();
        String message = messageArea.getText().trim();

        if (name.isEmpty() || markText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both name and mark.");
            return;
        }

        try {
            int mark = Integer.parseInt(markText);
            if (mark < 0 || mark > 100) {
                JOptionPane.showMessageDialog(this, "Mark must be between 0 and 100.");
                return;
            }

            studentManager.addStudent(new Student(name, mark, message));
            JOptionPane.showMessageDialog(this, "Information saved successfully!");

            nameField.setText("");
            markField.setText("");
            messageArea.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid mark! Please enter a number.");
        }
    }

    private void showHighestStudentPopup() {
        if (!studentManager.hasStudents()) {
            JOptionPane.showMessageDialog(this, "No students registered yet.");
            return;
        }

        Student topStudent = studentManager.getHighestMarkStudent();
        JOptionPane.showMessageDialog(this, "Highest Mark Student:\n" + topStudent.toString());
    }

    private void showAllStudentsPopup() {
        if (!studentManager.hasStudents()) {
            JOptionPane.showMessageDialog(this, "No students registered yet.");
            return;
        }

        StringBuilder sb = new StringBuilder("All Registered Students:\n");
        for (Student s : studentManager.getAllStudents()) {
            sb.append(s.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentMarksGUI().setVisible(true));
    }
}
