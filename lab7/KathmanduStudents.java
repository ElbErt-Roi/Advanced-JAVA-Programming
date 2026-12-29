/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

/**
 *
 * @author AlbErt
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class KathmanduStudents extends JFrame {

    JTable table;
    DefaultTableModel model;

    public KathmanduStudents() {

        setTitle("Kathmandu Student Records");
        setSize(850, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel(
            "Students From Kathmandu"
        );

        title.setHorizontalAlignment(JLabel.CENTER);

        String[] columns = {
            "ID", "Name", "Address", "Contact",
            "Faculty", "Level", "Email"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        add(title, "North");
        add(new JScrollPane(table), "Center");

        displayData();

        setVisible(true);
    }

    // Retrieve Kathmandu Students Using CallableStatement
    private void displayData() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root",
                ""
            );

            // Call Stored Procedure
            CallableStatement cs =
                con.prepareCall("{CALL GetKathmanduStudents()}");

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("contact"),
                    rs.getString("faculty"),
                    rs.getString("level"),
                    rs.getString("email")
                };

                model.addRow(row);
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                    this, "No Kathmandu Students Found!"
                );
            }

            rs.close();
            cs.close();
            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this, "Database Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new KathmanduStudents()
        );
    }
}

