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
import java.awt.event.*;

public class Q4WindowListener implements WindowListener {

    JFrame frame;

    void display() {

        // Create Frame
        frame = new JFrame("Window Events");

        // Add WindowListener
        frame.addWindowListener(this);

        // Set Frame Properties
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // When window is opened
    @Override
    public void windowOpened(WindowEvent e) {

        JOptionPane.showMessageDialog(
                frame, "Window Opened"
        );
    }

    // When window is closing
    @Override
    public void windowClosing(WindowEvent e) {

        JOptionPane.showMessageDialog(
                frame, "Window is Closing"
        );
    }

    // When window is closed
    @Override
    public void windowClosed(WindowEvent e) {
    }

    // When window is minimized
    @Override
    public void windowIconified(WindowEvent e) {

        JOptionPane.showMessageDialog(
                null, "Window Minimized"
        );
    }

    // When window is restored
    @Override
    public void windowDeiconified(WindowEvent e) {

        JOptionPane.showMessageDialog(
                frame, "Window Restored"
        );
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

    public static void main(String[] args) {

        Q4WindowListener obj = new  Q4WindowListener();
        obj.display();
    }
}

