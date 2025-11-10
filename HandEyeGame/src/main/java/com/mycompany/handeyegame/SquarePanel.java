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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SquarePanel extends JPanel {

    private int index;
    private SquareClickListener listener;

    public SquarePanel(int index, Color color, SquareClickListener listener) {
        this.index = index;
        this.listener = listener;
        setBackground(color);
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
        setLayout(new BorderLayout());

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (listener != null) {
                    listener.squareClicked(index);
                }
            }
        });
    }

    public void showX() {
        removeAll();
        JLabel xLabel = new JLabel("X", SwingConstants.CENTER);
        xLabel.setFont(new Font("Arial", Font.BOLD, 32));
        xLabel.setForeground(Color.RED);
        add(xLabel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    public void clear() {
        removeAll();
        revalidate();
        repaint();
    }

    public interface SquareClickListener {
        void squareClicked(int index);
    }
}
