/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3;

/**
 *
 * @author AlbErt
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q1keyListener implements KeyListener {

    JFrame frame;
    JPanel panel;
    JLabel lbl;

    void display() {

        // Label
        lbl = new JLabel("Press any key on keyboard...");
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(10, 5, 250, 20);

        // Panel
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.BLUE);
        panel.add(lbl);

        // Enable keyboard events
        panel.setFocusable(true);
        panel.addKeyListener(this);

        // Frame
        frame = new JFrame("Sample shapes...");
        frame.add(panel);

        frame.setSize(280, 170);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Set keyboard focus
        panel.requestFocusInWindow();
    }

    @Override
    public void keyTyped(KeyEvent e) {

        char key = e.getKeyChar();

        lbl.setText("Key typed: " + key);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Called when a key is pressed
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Called when a key is released
    }

    public static void main(String[] args) {

        Q1keyListener obj = new Q1keyListener();
        obj.display();
    }
}
