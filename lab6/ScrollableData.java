/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author AlbErt
 */

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ScrollableData extends JFrame {

    JTextField txtID, txtName, txtPrice;

    JButton btnFirst, btnPrevious, btnNext, btnLast;

    Connection con;
    Statement st;
    ResultSet rs;

    public ScrollableData() {

        setTitle("Data display form...");
        setSize(450, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ID Label and TextField
        JLabel lblID = new JLabel("ID:");
        lblID.setBounds(50, 30, 80, 25);
        add(lblID);

        txtID = new JTextField();
        txtID.setBounds(150, 30, 180, 25);
        add(txtID);

        // Name Label and TextField
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 70, 80, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(150, 70, 180, 25);
        add(txtName);

        // Price Label and TextField
        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(50, 110, 80, 25);
        add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(150, 110, 180, 25);
        add(txtPrice);

        // First Button
        btnFirst = new JButton("First");
        btnFirst.setBounds(30, 170, 80, 30);
        add(btnFirst);

        // Previous Button
        btnPrevious = new JButton("Previous");
        btnPrevious.setBounds(120, 170, 90, 30);
        add(btnPrevious);

        // Next Button
        btnNext = new JButton("Next");
        btnNext.setBounds(220, 170, 80, 30);
        add(btnNext);

        // Last Button
        btnLast = new JButton("Last");
        btnLast.setBounds(310, 170, 80, 30);
        add(btnLast);

        // Database Connection
        connectDatabase();

        // Button Actions
        btnFirst.addActionListener(e -> {
            try {
                if (rs.first()) {
                    showData();
                }
            } catch (SQLException ex) {
                showError(ex);
            }
        });

        btnPrevious.addActionListener(e -> {
            try {
                if (rs.previous()) {
                    showData();
                }
            } catch (SQLException ex) {
                showError(ex);
            }
        });

        btnNext.addActionListener(e -> {
            try {
                if (rs.next()) {
                    showData();
                }
            } catch (SQLException ex) {
                showError(ex);
            }
        });

        btnLast.addActionListener(e -> {
            try {
                if (rs.last()) {
                    showData();
                }
            } catch (SQLException ex) {
                showError(ex);
            }
        });

        setVisible(true);
    }

    // Connect to Database
    private void connectDatabase() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/product_db",
                "root",
                ""
            );

            st = con.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY
            );

            rs = st.executeQuery("SELECT * FROM products");

            // Display First Record
            if (rs.first()) {
                showData();
            } else {
                JOptionPane.showMessageDialog(
                    this, "No Records Found!"
                );
            }

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // Display Current Record
    private void showData() {

        try {
            txtID.setText(rs.getString("id"));
            txtName.setText(rs.getString("name"));
            txtPrice.setText(rs.getString("price"));

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // Display Error
    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(
            this, ex.getMessage(), "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new ScrollableData()
        );
    }
}
