/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab1;

/**
 *
 * @author AlbErt
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Q3differentFront extends JPanel {

    public Q3differentFront() {
        setPreferredSize(new Dimension(540, 300));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON
        );

        // 1. Plain SansSerif title
        g2.setColor(new Color(25, 25, 25));
        g2.setFont(new Font("SansSerif", Font.PLAIN, 22));
        g2.drawString("1. SansSerif Plain - Title Text", 30, 50);

        // 2. Bold Serif heading
        g2.setColor(new Color(25, 95, 180));
        g2.setFont(new Font("Serif", Font.BOLD, 20));
        g2.drawString("2. Serif Bold - Heading Emphasis", 30, 100);

        // 3. Italic Serif note
        g2.setColor(new Color(180, 65, 30));
        g2.setFont(new Font("Serif", Font.ITALIC, 18));
        g2.drawString("3. Serif Italic - Highlighted Note", 30, 150);

        // 4. Bold + Italic Monospaced snippet
        g2.setColor(new Color(35, 130, 75));
        g2.setFont(new Font("Monospaced", Font.BOLD | Font.ITALIC, 16));
        g2.drawString("4. Monospaced Bold+Italic - Code Style", 30, 200);

        // 5. Monospaced plain caption
        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font("Monospaced", Font.PLAIN, 14));
        g2.drawString("5. Monospaced Plain - Baseline Caption", 30, 245);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Styled Text with Graphics");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new Q3differentFront());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}