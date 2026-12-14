/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab1;

/**
 *
 * @author AlbErt
 */
import java.awt.*;
import javax.swing.*;

public class Q1ColorChooser {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JColorChooser Background Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel canvasPanel = new JPanel();
            canvasPanel.setPreferredSize(new Dimension(400, 250));
            canvasPanel.setBackground(Color.WHITE);
            canvasPanel.setOpaque(true);

            JButton pickColorButton = new JButton("Choose Background Color");
            pickColorButton.addActionListener(e -> {
                Color currentColor = canvasPanel.getBackground();
                Color chosenColor = JColorChooser.showDialog(
                        frame,
                        "Select a Background Color",
                        currentColor
                );

                // showDialog returns null if the user cancels or closes the dialog
                if (chosenColor != null) {
                    canvasPanel.setBackground(chosenColor);
                }
            });

            JPanel controlPanel = new JPanel();
            controlPanel.add(pickColorButton);

            frame.add(canvasPanel, BorderLayout.CENTER);
            frame.add(controlPanel, BorderLayout.SOUTH);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}