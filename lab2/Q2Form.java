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

public class Q2Form implements ActionListener {

    JFrame frame;
    JPanel panel;

    JLabel lblname, lblpassword, lblcountry;
    JLabel lblgender, lbllevel, lblpackage;

    JTextField txtname;
    JPasswordField txtpassword;

    JComboBox<String> cmbcountry;

    JCheckBox cbMale, cbFemale;

    JList<String> listlevel;

    JRadioButton rbStandard, rbPremium;
    ButtonGroup packageGroup;

    JButton btnSubmit;

    void display() {

        // Name
        lblname = new JLabel("Name");
        lblname.setBounds(45, 55, 100, 20);

        txtname = new JTextField();
        txtname.setBounds(200, 55, 115, 20);

        // Password
        lblpassword = new JLabel("Password");
        lblpassword.setBounds(45, 85, 100, 20);

        txtpassword = new JPasswordField();
        txtpassword.setBounds(200, 85, 115, 20);

        // Country
        lblcountry = new JLabel("Select Country");
        lblcountry.setBounds(45, 115, 120, 20);

        String country[] = {
            "Nepal", "India", "China", "USA", "Japan"
        };

        cmbcountry = new JComboBox<>(country);
        cmbcountry.setBounds(200, 115, 115, 25);

        // Gender
        lblgender = new JLabel("Gender");
        lblgender.setBounds(45, 150, 100, 20);

        cbMale = new JCheckBox("Male");
        cbMale.setBounds(200, 150, 70, 20);

        cbFemale = new JCheckBox("Female");
        cbFemale.setBounds(280, 150, 80, 20);

        // Level
        lbllevel = new JLabel("Select Level");
        lbllevel.setBounds(45, 180, 100, 20);

        String level[] = {
            "Schooling",
            "Intermediate",
            "Bachelors",
            "Masters"
        };

        listlevel = new JList<>(level);
        listlevel.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scroll = new JScrollPane(listlevel);
        scroll.setBounds(200, 180, 155, 60);

        // Package
        lblpackage = new JLabel("Select package");
        lblpackage.setBounds(45, 265, 120, 20);

        rbStandard = new JRadioButton("Standard");
        rbStandard.setBounds(200, 265, 90, 20);

        rbPremium = new JRadioButton("Premium");
        rbPremium.setBounds(280, 265, 90, 20);

        packageGroup = new ButtonGroup();
        packageGroup.add(rbStandard);
        packageGroup.add(rbPremium);

        // Submit Button
        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(165, 320, 80, 25);
        btnSubmit.addActionListener(this);

        // Panel
        panel = new JPanel();
        panel.setLayout(null);

        panel.add(lblname);
        panel.add(txtname);

        panel.add(lblpassword);
        panel.add(txtpassword);

        panel.add(lblcountry);
        panel.add(cmbcountry);

        panel.add(lblgender);
        panel.add(cbMale);
        panel.add(cbFemale);

        panel.add(lbllevel);
        panel.add(scroll);

        panel.add(lblpackage);
        panel.add(rbStandard);
        panel.add(rbPremium);

        panel.add(btnSubmit);

        // Frame
        frame = new JFrame("Register Form...");
        frame.add(panel);

        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnSubmit) {

            String name = txtname.getText();
            String password = new String(
                txtpassword.getPassword()
            );

            String country = (String) cmbcountry.getSelectedItem();

            String gender = "";

            if (cbMale.isSelected()) {
                gender += "Male ";
            }

            if (cbFemale.isSelected()) {
                gender += "Female ";
            }

            String level = listlevel.getSelectedValue();

            String packages = "";

            if (rbStandard.isSelected()) {
                packages = "Standard";
            } else if (rbPremium.isSelected()) {
                packages = "Premium";
            }

            // Validation
            if (name.isEmpty() || password.isEmpty()
                    || gender.isEmpty() || level == null
                    || packages.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame, "Please fill up all data!"
                );

            } else {

                JOptionPane.showMessageDialog(
                    frame,
                    "Registration Successful!\n"
                    + "Name: " + name
                    + "\nCountry: " + country
                    + "\nGender: " + gender
                    + "\nLevel: " + level
                    + "\nPackage: " + packages
                );
            }
        }
    }

    public static void main(String[] args) {

        Q2Form obj = new Q2Form();
        obj.display();
    }
}
