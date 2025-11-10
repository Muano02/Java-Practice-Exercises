/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author muano
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FavouriteMovieGUI extends JFrame {

    private Movie movie;
    private JButton descriptionButton, actorsButton;

    public FavouriteMovieGUI(Movie movie) {
        this.movie = movie;

        // JFrame setup
        setTitle(movie.getTitle());
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 60));
        setLayout(new FlowLayout());

        // Labels for info
        for (String infoText : movie.getInfo()) {
            JLabel label = new JLabel(infoText);
            label.setForeground(Color.WHITE);
            add(label);
        }

        // Buttons
        descriptionButton = new JButton("Show Description");
        actorsButton = new JButton("Show Main Actors");

        // Button colors
        descriptionButton.setBackground(new Color(100, 150, 200));
        actorsButton.setBackground(new Color(150, 200, 150));

        // Button actions
        descriptionButton.addActionListener(e ->
            JOptionPane.showMessageDialog(this, movie.getDescription(), "Description", JOptionPane.INFORMATION_MESSAGE)
        );

        actorsButton.addActionListener(e ->
            JOptionPane.showMessageDialog(this, String.join("\n", movie.getActors()), "Main Actors", JOptionPane.INFORMATION_MESSAGE)
        );

        // Add buttons
        add(descriptionButton);
        add(actorsButton);

        setVisible(true);
    }
}
