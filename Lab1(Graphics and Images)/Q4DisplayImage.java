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
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Q4DisplayImage extends JPanel {

    private final BufferedImage img1;
    private final BufferedImage img2;
    private final BufferedImage img3;

    public Q4DisplayImage(String path1, String path2, String path3)
            throws IOException {

        img1 = loadImage(path1);
        img2 = loadImage(path2);
        img3 = loadImage(path3);

        setPreferredSize(new Dimension(780, 420));
        setBackground(Color.WHITE);
    }

    private BufferedImage loadImage(String path) throws IOException {

        File file = new File(path);

        if (!file.exists()) {
            throw new IOException("Image not found: " + file.getAbsolutePath());
        }

        BufferedImage image = ImageIO.read(file);

        if (image == null) {
            throw new IOException("Unsupported image format: " + path);
        }

        return image;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BILINEAR
        );

         // Display first image
        g.drawImage(img1, 50, 80, this);

        // Display second image
        g.drawImage(img2, 250, 80, this);

        // Display third image with specified size
        g.drawImage(img3, 150, 250, 200, 120, this);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                Q4DisplayImage panel = new Q4DisplayImage(
                    "C:/Users/AlbErt/Documents/NetBeansProjects/JavaProgramming/src/lab1/images1.jpeg",
                    "C:/Users/AlbErt/Documents/NetBeansProjects/JavaProgramming/src/lab1/images.jpeg",
                    "C:/Users/AlbErt/Documents/NetBeansProjects/JavaProgramming/src/lab1/images2.jpg"
                );

                JFrame frame = new JFrame("Display Three Images");

                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(panel);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                    null,
                    ex.getMessage(),
                    "Image Loading Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
