/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.handeyegame;

/**
 *
 * @author muano
 */
import javax.swing.*;
import java.awt.*;

public class HandEyeGame extends JFrame {

    public HandEyeGame() {
        setTitle("Hand-Eye Coordination Game");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Instruction label
        JLabel instructionLabel = new JLabel("Click the X as fast as you can! Score: 0", SwingConstants.CENTER);
        instructionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(instructionLabel, BorderLayout.NORTH);

        // Game board
        GameBoard board = new GameBoard(instructionLabel);
        add(board, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HandEyeGame());
    }
}

