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
import java.awt.*;
import java.sql.*;

public class StudentPreparedStatement extends JFrame {

    JTextField txtName, txtAddress, txtContact, txtEmail;
    JComboBox<String> cmbFaculty, cmbLevel;
    JButton btnSubmit, btnView;

    Connection con;

    public StudentPreparedStatement() {

        setTitle("Student Registration Form");
        setSize(450, 420);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Student Registration Form");
        title.setBounds(120, 15, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title);

        addLabel("Name:", 60, 65);
        txtName = addTextField(170, 65);

        addLabel("Address:", 60, 105);
        txtAddress = addTextField(170, 105);

        addLabel("Contact:", 60, 145);
        txtContact = addTextField(170, 145);

        addLabel("Faculty:", 60, 185);
        cmbFaculty = new JComboBox<>(
            new String[]{"BCA", "BIM", "BBS", "BIT"}
        );
        cmbFaculty.setBounds(170, 185, 180, 25);
        add(cmbFaculty);

        addLabel("Level:", 60, 225);
        cmbLevel = new JComboBox<>(
            new String[]{"Bachelor", "Master", "Diploma"}
        );
        cmbLevel.setBounds(170, 225, 180, 25);
        add(cmbLevel);

        addLabel("Email:", 60, 265);
        txtEmail = addTextField(170, 265);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(100, 320, 100, 30);
        add(btnSubmit);

        btnView = new JButton("View Data");
        btnView.setBounds(220, 320, 110, 30);
        add(btnView);

        btnSubmit.addActionListener(e -> insertData());
        btnView.addActionListener(e -> viewData());

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 100, 25);
        add(label);
    }

    private JTextField addTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 180, 25);
        add(field);
        return field;
    }

    // Insert Data Using PreparedStatement
    private void insertData() {

        String sql = "INSERT INTO students "
                + "(name, address, contact, faculty, level, email) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root", ""
            );

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, txtName.getText());
            pst.setString(2, txtAddress.getText());
            pst.setString(3, txtContact.getText());
            pst.setString(4, cmbFaculty.getSelectedItem().toString());
            pst.setString(5, cmbLevel.getSelectedItem().toString());
            pst.setString(6, txtEmail.getText());

            int result = pst.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(
                    this, "Student Inserted Successfully!"
                );

                txtName.setText("");
                txtAddress.setText("");
                txtContact.setText("");
                txtEmail.setText("");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this, "Error: " + e.getMessage()
            );
        }
    }

    // View Data Using PreparedStatement
    private void viewData() {

        JFrame frame = new JFrame("Student Records");
        frame.setSize(850, 350);
        frame.setLocationRelativeTo(this);

        String[] columns = {
            "ID", "Name", "Address", "Contact",
            "Faculty", "Level", "Email"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root", ""
            );

            String sql = "SELECT * FROM students";

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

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

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                frame, "Error: " + e.getMessage()
            );
        }

        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new StudentPreparedStatement()
        );
    }
}
