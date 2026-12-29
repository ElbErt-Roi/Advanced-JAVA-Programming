/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miniproject;

/**
 *
 * @author AlbErt
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class StudentRegistration extends JFrame {

    JTextField txtId, txtName, txtAddress;
    JTextField txtContact, txtEmail;

    JComboBox<String> cmbFaculty, cmbLevel;

    JButton btnAdd, btnUpdate, btnDelete, btnClear;

    JTable table;
    DefaultTableModel model;

    public StudentRegistration() {

        setTitle("Student Registration System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel title = new JLabel(
            "STUDENT REGISTRATION SYSTEM",
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        add(title, BorderLayout.NORTH);

        // Registration Form
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(
            BorderFactory.createTitledBorder("Student Information")
        );

        txtId = new JTextField();
        txtId.setEditable(false);

        txtName = new JTextField();
        txtAddress = new JTextField();
        txtContact = new JTextField();
        txtEmail = new JTextField();

        cmbFaculty = new JComboBox<>(new String[]{
            "BCA", "BIM", "BBS", "BIT", "BSW"
        });

        cmbLevel = new JComboBox<>(new String[]{
            "Bachelor", "Master", "Diploma"
        });

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(txtName);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(txtAddress);

        formPanel.add(new JLabel("Contact:"));
        formPanel.add(txtContact);

        formPanel.add(new JLabel("Faculty:"));
        formPanel.add(cmbFaculty);

        formPanel.add(new JLabel("Level:"));
        formPanel.add(cmbLevel);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        btnAdd = new JButton("Add Student");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.CENTER);

        // JTable
        String[] columns = {
            "ID", "Name", "Address", "Contact",
            "Faculty", "Level", "Email"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(
            BorderFactory.createTitledBorder("Student Records")
        );

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Layout: form on top and table below
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 15, 15, 15)
        );

        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(tablePanel, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        // Button Events
        btnAdd.addActionListener(e -> addStudent());

        btnUpdate.addActionListener(e -> updateStudent());

        btnDelete.addActionListener(e -> deleteStudent());

        btnClear.addActionListener(e -> clearFields());

        // Table Row Selection
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row != -1) {

                    txtId.setText(model.getValueAt(row, 0).toString());
                    txtName.setText(model.getValueAt(row, 1).toString());
                    txtAddress.setText(model.getValueAt(row, 2).toString());
                    txtContact.setText(model.getValueAt(row, 3).toString());
                    cmbFaculty.setSelectedItem(
                        model.getValueAt(row, 4).toString()
                    );
                    cmbLevel.setSelectedItem(
                        model.getValueAt(row, 5).toString()
                    );
                    txtEmail.setText(model.getValueAt(row, 6).toString());
                }
            }
        });

        // Load Existing Records
        loadStudents();

        setVisible(true);
    }

    // CREATE: Insert Student
    private void addStudent() {

        if (!validateFields()) {
            return;
        }

        String sql = "INSERT INTO students "
            + "(name, address, contact, faculty, level, email) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, txtName.getText().trim());
            pst.setString(2, txtAddress.getText().trim());
            pst.setString(3, txtContact.getText().trim());
            pst.setString(4, cmbFaculty.getSelectedItem().toString());
            pst.setString(5, cmbLevel.getSelectedItem().toString());
            pst.setString(6, txtEmail.getText().trim());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                this, "Student Added Successfully!"
            );

            loadStudents();
            clearFields();

        } catch (SQLException e) {
            showError(e);
        }
    }

    // READ: Display Student Records
    private void loadStudents() {

        model.setRowCount(0);

        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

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

        } catch (SQLException e) {
            showError(e);
        }
    }

    // UPDATE: Modify Student
    private void updateStudent() {

        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please select a student to update!"
            );
            return;
        }

        if (!validateFields()) {
            return;
        }

        String sql = "UPDATE students SET name=?, address=?, "
            + "contact=?, faculty=?, level=?, email=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, txtName.getText().trim());
            pst.setString(2, txtAddress.getText().trim());
            pst.setString(3, txtContact.getText().trim());
            pst.setString(4, cmbFaculty.getSelectedItem().toString());
            pst.setString(5, cmbLevel.getSelectedItem().toString());
            pst.setString(6, txtEmail.getText().trim());
            pst.setInt(7, Integer.parseInt(txtId.getText()));

            int result = pst.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(
                    this, "Student Updated Successfully!"
                );

                loadStudents();
                clearFields();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    // DELETE: Remove Student
    private void deleteStudent() {

        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please select a student to delete!"
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this student?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, Integer.parseInt(txtId.getText()));

            int result = pst.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                    this, "Student Deleted Successfully!"
                );

                loadStudents();
                clearFields();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    // Clear Input Fields
    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtAddress.setText("");
        txtContact.setText("");
        txtEmail.setText("");

        cmbFaculty.setSelectedIndex(0);
        cmbLevel.setSelectedIndex(0);

        table.clearSelection();
    }

    // Validate Input Fields
    private boolean validateFields() {

        if (txtName.getText().trim().isEmpty()
                || txtAddress.getText().trim().isEmpty()
                || txtContact.getText().trim().isEmpty()
                || txtEmail.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );

            return false;
        }

        if (!txtEmail.getText().trim().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid email address!"
            );

            return false;
        }

        return true;
    }

    // Display Database Errors
    private void showError(SQLException e) {

        JOptionPane.showMessageDialog(
            this,
            "Database Error: " + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new StudentRegistration()
        );
    }
}
