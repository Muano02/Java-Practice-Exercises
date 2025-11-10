/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author muano
 */
// Movie.java
public class Movie {
    private String title;
    private String description;
    private String[] actors;
    private String[] info;

    public Movie(String title, String description, String[] actors, String[] info) {
        this.title = title;
        this.description = description;
        this.actors = actors;
        this.info = info;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String[] getActors() { return actors; }
    public String[] getInfo() { return info; }
}

