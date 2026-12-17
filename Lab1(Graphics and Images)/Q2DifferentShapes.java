/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab1;

/**
 *
 * @author AlbErt
 */
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Q2DifferentShapes extends JPanel {

    public Q2DifferentShapes() {
        setPreferredSize(new Dimension(520, 320));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // 1. Line: (x1, y1) to (x2, y2)
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2f));
        g2.drawLine(30, 40, 220, 40);

        // 2. Rectangle (outlined): (x, y, width, height)
        g2.setColor(new Color(30, 115, 200));
        g2.drawRect(30, 70, 160, 90);

        // 3. Filled rectangle
        g2.setColor(new Color(200, 225, 250));
        g2.fillRect(215, 70, 120, 90);

        // 4. Oval: bounding box (x, y, width, height) with width != height
        g2.setColor(new Color(210, 80, 40));
        g2.setStroke(new BasicStroke(2.5f));
        g2.drawOval(30, 185, 170, 90);

        // 5. Circle: oval with equal width and height (diameter = 100)
        g2.setColor(new Color(40, 150, 90));
        g2.fillOval(235, 180, 100, 100);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Drawing Shapes with Graphics");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new Q2DifferentShapes());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}