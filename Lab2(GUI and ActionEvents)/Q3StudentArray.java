/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

/**
 *
 * @author AlbErt
 */

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {

    String name, address, contact, faculty, level, email;

    Student(String name, String address, String contact,
            String faculty, String level, String email) {

        this.name = name;
        this.address = address;
        this.contact = contact;
        this.faculty = faculty;
        this.level = level;
        this.email = email;
    }

    public String toString() {

        return "Name: " + name
                + "\nAddress: " + address
                + "\nContact: " + contact
                + "\nFaculty: " + faculty
                + "\nLevel: " + level
                + "\nEmail: " + email
                + "\n-------------------------\n";
    }
}

public class Q3StudentArray implements ActionListener {

    JFrame frame;
    JPanel panel;

    JLabel lbltitle, lblname, lbladdress;
    JLabel lblcontact, lblfaculty, lbllevel, lblemail;

    JTextField txtname, txtaddress, txtcontact, txtemail;

    JComboBox<String> cmbfaculty, cmblevel;

    JButton btnSubmit;

    // ArrayList to store three students
    ArrayList<Student> students = new ArrayList<>();

    void display() {

        // Title
        lbltitle = new JLabel("Student Registration Form");
        lbltitle.setBounds(55, 15, 200, 25);

        // Name
        lblname = new JLabel("Name");
        lblname.setBounds(30, 50, 70, 20);

        txtname = new JTextField();
        txtname.setBounds(120, 50, 110, 20);

        // Address
        lbladdress = new JLabel("Address");
        lbladdress.setBounds(30, 75, 70, 20);

        txtaddress = new JTextField();
        txtaddress.setBounds(120, 75, 110, 20);

        // Contact
        lblcontact = new JLabel("Contact");
        lblcontact.setBounds(30, 100, 70, 20);

        txtcontact = new JTextField();
        txtcontact.setBounds(120, 100, 110, 20);

        // Faculty
        lblfaculty = new JLabel("Faculty");
        lblfaculty.setBounds(30, 125, 70, 20);

        String faculty[] = {
            "Select Faculty",
            "Science",
            "Management",
            "Humanities",
            "Education"
        };

        cmbfaculty = new JComboBox<>(faculty);
        cmbfaculty.setBounds(120, 125, 110, 20);

        // Level
        lbllevel = new JLabel("Level");
        lbllevel.setBounds(30, 150, 70, 20);

        String level[] = {
            "Select Level",
            "Bachelor",
            "Master",
            "PhD"
        };

        cmblevel = new JComboBox<>(level);
        cmblevel.setBounds(120, 150, 110, 20);

        // Email
        lblemail = new JLabel("Email");
        lblemail.setBounds(30, 175, 70, 20);

        txtemail = new JTextField();
        txtemail.setBounds(120, 175, 110, 20);

        // Submit Button
        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(120, 210, 60, 25);
        btnSubmit.addActionListener(this);

        // Panel
        panel = new JPanel();
        panel.setLayout(null);

        panel.add(lbltitle);
        panel.add(lblname);
        panel.add(txtname);
        panel.add(lbladdress);
        panel.add(txtaddress);
        panel.add(lblcontact);
        panel.add(txtcontact);
        panel.add(lblfaculty);
        panel.add(cmbfaculty);
        panel.add(lbllevel);
        panel.add(cmblevel);
        panel.add(lblemail);
        panel.add(txtemail);
        panel.add(btnSubmit);

        // Frame
        frame = new JFrame("Form1");
        frame.add(panel);

        frame.setSize(270, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnSubmit) {

            String name = txtname.getText();
            String address = txtaddress.getText();
            String contact = txtcontact.getText();
            String faculty = (String) cmbfaculty.getSelectedItem();
            String level = (String) cmblevel.getSelectedItem();
            String email = txtemail.getText();

            // Validation
            if (name.isEmpty() || address.isEmpty()
                    || contact.isEmpty() || email.isEmpty()
                    || cmbfaculty.getSelectedIndex() == 0
                    || cmblevel.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        frame, "Please fill all fields!"
                );

            } else {

                // Creating Student object
                Student s = new Student(
                        name, address, contact,
                        faculty, level, email
                );

                // Adding object to ArrayList
                students.add(s);

                JOptionPane.showMessageDialog(
                        frame,
                        "Student " + students.size()
                        + " Registered Successfully!"
                );

                // Clear fields
                txtname.setText("");
                txtaddress.setText("");
                txtcontact.setText("");
                txtemail.setText("");
                cmbfaculty.setSelectedIndex(0);
                cmblevel.setSelectedIndex(0);

                // Display after registering three students
                if (students.size() == 3) {

                    displayStudents();

                    btnSubmit.setEnabled(false);
                }
            }
        }
    }

    // Display all three students
    void displayStudents() {

        JFrame resultFrame = new JFrame("Registered Students");

        JTextArea area = new JTextArea();

        area.setEditable(false);

        for (int i = 0; i < students.size(); i++) {

            area.append("Student " + (i + 1) + "\n");
            area.append(students.get(i).toString());
        }

        JScrollPane scroll = new JScrollPane(area);

        resultFrame.add(scroll);

        resultFrame.setSize(400, 400);
        resultFrame.setLocationRelativeTo(null);
        resultFrame.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        resultFrame.setVisible(true);
    }

    public static void main(String[] args) {

       Q3StudentArray obj = new Q3StudentArray();
        obj.display();
    }
}

