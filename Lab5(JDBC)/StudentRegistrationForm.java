/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentRegistrationForm extends JFrame {

    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; // Set your MySQL password

    private final JTextField txtName = new JTextField(20);
    private final JTextField txtAddress = new JTextField(20);
    private final JTextField txtContact = new JTextField(20);
    private final JComboBox<String> cmbFaculty = new JComboBox<>(
            new String[]{"Select Faculty", "Science & IT", "Management", "Humanities", "Engineering"}
    );
    private final JComboBox<String> cmbLevel = new JComboBox<>(
            new String[]{"Select Level", "Bachelor", "Master", "Diploma"}
    );
    private final JTextField txtEmail = new JTextField(20);
    private final JButton btnSubmit = new JButton("Submit");
    private final JButton btnViewRecords = new JButton("View Records");

    public StudentRegistrationForm() {
        setTitle("Form1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 430);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(10, 15));
        root.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Student Registration Form", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        root.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addField(formPanel, gbc, 0, "Name", txtName);
        addField(formPanel, gbc, 1, "Address", txtAddress);
        addField(formPanel, gbc, 2, "Contact", txtContact);
        addField(formPanel, gbc, 3, "Faculty", cmbFaculty);
        addField(formPanel, gbc, 4, "Level", cmbLevel);
        addField(formPanel, gbc, 5, "Email", txtEmail);

        root.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        buttonPanel.add(btnSubmit);
        buttonPanel.add(btnViewRecords);
        root.add(buttonPanel, BorderLayout.SOUTH);

        add(root);

        btnSubmit.addActionListener(e -> insertStudent());
        btnViewRecords.addActionListener(e -> new StudentDisplayForm().setVisible(true));
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent input) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.3;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(input, gbc);
    }

    private void insertStudent() {
        String name = txtName.getText().trim();
        String address = txtAddress.getText().trim();
        String contact = txtContact.getText().trim();
        String faculty = (String) cmbFaculty.getSelectedItem();
        String level = (String) cmbLevel.getSelectedItem();
        String email = txtEmail.getText().trim();

        if (name.isEmpty() || address.isEmpty() || contact.isEmpty() || email.isEmpty()
                || cmbFaculty.getSelectedIndex() == 0 || cmbLevel.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please fill all fields and select Faculty/Level.");
            return;
        }

        String sql = "INSERT INTO students (name, address, contact, faculty, level, email) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, address);
                ps.setString(3, contact);
                ps.setString(4, faculty);
                ps.setString(5, level);
                ps.setString(6, email);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Student registered successfully!");
                    clearForm();

                    // Open the second form to display the saved data
                   StudentDisplayForm recordsForm = new StudentDisplayForm();
                    recordsForm.setVisible(true);
                }
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + ex.getMessage());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtAddress.setText("");
        txtContact.setText("");
        cmbFaculty.setSelectedIndex(0);
        cmbLevel.setSelectedIndex(0);
        txtEmail.setText("");
        txtName.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm().setVisible(true));
    }
}