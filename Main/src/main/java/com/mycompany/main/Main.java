/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.main;

/**
 *
 * @author muano
 */
public class Main {

    public static void main(String[] args) {
        // Create movie data
        String[] actors = {"Elijah Wood", "Ian McKellen", "Viggo Mortensen", "Orlando Bloom"};
        String[] info = {"Release Year: 2001", "Director: Peter Jackson", "Genre: Fantasy / Adventure"};

        Movie lotr = new Movie(
                "The Lord of the Rings: The Fellowship of the Ring",
                "An epic fantasy adventure where a young hobbit, Frodo, must destroy the One Ring to save Middle-earth.",
                actors,
                info
        );

        // Launch GUI
        SwingUtilities.invokeLater(() -> new FavouriteMovieGUI(lotr));
    }
}
