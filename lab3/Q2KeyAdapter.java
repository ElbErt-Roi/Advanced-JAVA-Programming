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

public class Q2KeyAdapter {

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

        // Implement KeyAdapter
        panel.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                lbl.setText("Key pressed: "
                        + KeyEvent.getKeyText(e.getKeyCode()));
            }

            @Override
            public void keyReleased(KeyEvent e) {

                lbl.setText("Key released: "
                        + KeyEvent.getKeyText(e.getKeyCode()));
            }
        });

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

    public static void main(String[] args) {

        Q2KeyAdapter obj = new Q2KeyAdapter();
        obj.display();
    }
}
