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

public class Q5OddEven{

    JFrame frame;
    JPanel panel;

    JLabel lblnumber, lblodd, lbleven;

    JTextField txtnumber;

    void display() {

        // Number Label
        lblnumber = new JLabel("Enter Number:");
        lblnumber.setBounds(30, 30, 100, 20);

        // TextField
        txtnumber = new JTextField();
        txtnumber.setBounds(140, 30, 120, 25);

        // Odd Sum Label
        lblodd = new JLabel("Sum of Odd Numbers: 0");
        lblodd.setBounds(30, 80, 250, 20);

        // Even Sum Label
        lbleven = new JLabel("Sum of Even Numbers: 0");
        lbleven.setBounds(30, 120, 250, 20);

        // Panel
        panel = new JPanel();
        panel.setLayout(null);

        panel.add(lblnumber);
        panel.add(txtnumber);
        panel.add(lblodd);
        panel.add(lbleven);

        // KeyAdapter
        txtnumber.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                calculateOdd();
            }

            @Override
            public void keyReleased(KeyEvent e) {

                calculateEven();
            }
        });

        // Frame
        frame = new JFrame("Odd and Even Sum");
        frame.add(panel);

        frame.setSize(350, 230);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Calculate sum of odd numbers
    void calculateOdd() {

        try {

            int n = Integer.parseInt(txtnumber.getText());
            int sum = 0;

            for (int i = 1; i <= n; i += 2) {

                sum = sum + i;
            }

            lblodd.setText("Sum of Odd Numbers: " + sum);

        } catch (NumberFormatException e) {

            lblodd.setText("Sum of Odd Numbers: 0");
        }
    }

    // Calculate sum of even numbers
    void calculateEven() {

        try {

            int n = Integer.parseInt(txtnumber.getText());
            int sum = 0;

            for (int i = 2; i <= n; i += 2) {

                sum = sum + i;
            }

            lbleven.setText("Sum of Even Numbers: " + sum);

        } catch (NumberFormatException e) {

            lbleven.setText("Sum of Even Numbers: 0");
        }
    }

    public static void main(String[] args) {

       Q5OddEven obj = new Q5OddEven();
        obj.display();
    }
}
