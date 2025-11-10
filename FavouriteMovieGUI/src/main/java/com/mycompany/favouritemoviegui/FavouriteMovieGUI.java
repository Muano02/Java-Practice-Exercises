/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.favouritemoviegui;

/**
 *
 * @author muano
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FavouriteMovieGUI extends JFrame {

    private JButton descriptionButton;
    private JButton actorsButton;
    private JLabel infoLabel1;
    private JLabel infoLabel2;
    private JLabel infoLabel3;

    public FavouriteMovieGUI() {
        // Set JFrame properties
        setTitle("The Lord of the Rings: The Fellowship of the Ring");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 60)); // dark blue background
        setLayout(new FlowLayout());

        // Labels with interesting info
        infoLabel1 = new JLabel("Release Year: 2001");
        infoLabel1.setForeground(Color.WHITE);

        infoLabel2 = new JLabel("Director: Peter Jackson");
        infoLabel2.setForeground(Color.WHITE);

        infoLabel3 = new JLabel("Genre: Fantasy / Adventure");
        infoLabel3.setForeground(Color.WHITE);

        // Buttons
        descriptionButton = new JButton("Show Description");
        actorsButton = new JButton("Show Main Actors");

        // Set button colors
        descriptionButton.setBackground(new Color(100, 150, 200));
        actorsButton.setBackground(new Color(150, 200, 150));

        // Add action listeners
        descriptionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(FavouriteMovieGUI.this,
                        "An epic fantasy adventure where a young hobbit, Frodo, " +
                        "must destroy the One Ring to save Middle-earth.",
                        "Movie Description", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        actorsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(FavouriteMovieGUI.this,
                        "Main Actors:\n- Elijah Wood (Frodo Baggins)\n- Ian McKellen (Gandalf)\n- Viggo Mortensen (Aragorn)\n- Orlando Bloom (Legolas)",
                        "Main Actors", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Add components to JFrame
        add(infoLabel1);
        add(infoLabel2);
        add(infoLabel3);
        add(descriptionButton);
        add(actorsButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        // Run GUI in Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FavouriteMovieGUI();
            }
        });
    }
}
