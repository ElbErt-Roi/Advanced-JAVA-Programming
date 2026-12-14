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

public class Q3DisplayCircle extends JPanel implements MouseListener {

    JFrame frame;

    int x = -1, y = -1;

    void display() {

        // Set background color
        setBackground(Color.WHITE);

        // Add MouseListener
        addMouseListener(this);

        // Create Frame
        frame = new JFrame("Click your mouse...");

        frame.add(this);

        frame.setSize(250, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void mousePressed(MouseEvent e) {

        // Get mouse position
        x = e.getX();
        y = e.getY();

        // Refresh panel
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Display circle
        if (x != -1 && y != -1) {

            g.setColor(Color.BLUE);

            g.fillOval(x - 12, y - 12, 25, 25);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    public static void main(String[] args) {

        Q3DisplayCircle obj = new Q3DisplayCircle();
        obj.display();
    }
}
