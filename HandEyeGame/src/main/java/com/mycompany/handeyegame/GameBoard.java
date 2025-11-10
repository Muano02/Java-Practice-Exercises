/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.handeyegame;

/**
 *
 * @author muano
 */
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GameBoard extends JPanel implements SquarePanel.SquareClickListener {

    private SquarePanel[] squares;
    private int xPosition = -1;
    private int clicks = 0;
    private final int totalClicks = 10;
    private JLabel instructionLabel;

    public GameBoard(JLabel instructionLabel) {
        this.instructionLabel = instructionLabel;
        setLayout(new GridLayout(5, 4));
        squares = new SquarePanel[20];

        for (int i = 0; i < 20; i++) {
            Color color = (i / 4 + i % 4) % 2 == 0 ? Color.WHITE : Color.BLACK;
            squares[i] = new SquarePanel(i, color, this);
            add(squares[i]);
        }

        placeX();
    }

    private void placeX() {
        Random rand = new Random();
        int newPos;
        do {
            newPos = rand.nextInt(squares.length);
        } while (newPos == xPosition);

        if (xPosition >= 0) squares[xPosition].clear();
        xPosition = newPos;
        squares[xPosition].showX();
    }

    @Override
    public void squareClicked(int index) {
        if (index == xPosition) {
            clicks++;
            instructionLabel.setText("Click the X as fast as you can! Score: " + clicks);

            if (clicks >= totalClicks) {
                JOptionPane.showMessageDialog(this, "Congratulations! You clicked the X 10 times!");
                System.exit(0);
            } else {
                placeX();
            }
        }
    }
}

