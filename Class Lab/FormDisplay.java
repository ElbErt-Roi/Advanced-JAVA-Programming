/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AlbErt
 */


import javax.swing.*;
import java.awt.event.*;

public class FormDisplay implements ActionListener{
    JButton btnRegister;
    JLabel lblname, lbladdress, lbllevel;
    JTextField txtname, txtaddress, txtlevel;
    JFrame frame;
    JPanel panel;
    
    void display(){
        lblname = new JLabel("Enter name: ");
        lblname.setBounds(20, 20, 100, 20);
        txtname = new JTextField(10);
        txtname.setBounds(140, 20, 100, 20);
        
        lbladdress = new JLabel("Enter address: ");
        lbladdress.setBounds(20, 40, 100, 20);
        txtaddress = new JTextField(10);
        txtaddress.setBounds(140, 40, 100, 20);
        
        lbllevel = new JLabel("Enter level: ");
        lbllevel.setBounds(20, 60, 100, 20);
        txtlevel = new JTextField(10);
        txtlevel.setBounds(140, 60, 100, 20);
        
        btnRegister = new JButton("Register");
        btnRegister.setBounds(140, 90, 100, 20);
        btnRegister.addActionListener(this);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.add(lblname); panel.add(lbladdress); panel.add(lbllevel);
        panel.add(txtname); panel.add(txtaddress); panel.add(txtlevel);
        panel.add(btnRegister);
        
        frame = new JFrame("Registration Form");
        frame.add(panel);
        frame.setSize(300, 250);
        
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource().equals(btnRegister)){
            boolean flag = txtname.getText().isEmpty() || txtaddress.getText().isEmpty() || txtlevel.getText().isEmpty();
            if(!flag){
                JOptionPane.showMessageDialog(frame,"Data Registered Successfully");

                String name = txtname.getText();
                String address = txtaddress.getText();
                String level = txtlevel.getText();

                registeredData(name, address, level); //calling function to display registered data
            }else{
                JOptionPane.showMessageDialog(frame, "Please fill up all data...");
            }
        }
    }
    
    //Display registered data in a new frame
    void registeredData(String name, String address, String level){
        
        lblname = new JLabel("Enter name: ");
        lblname.setBounds(20, 20, 100, 20);
        lbladdress = new JLabel("Enter address: ");
        lbladdress.setBounds(20, 40, 100, 20);
        lbllevel = new JLabel("Enter level: ");
        lbllevel.setBounds(20, 60, 100, 20);
        
        JLabel lbl_name = new JLabel(name);
        lbl_name.setBounds(140, 20, 100, 20);
        JLabel lbl_address = new JLabel(address);
        lbl_address.setBounds(140, 40, 100, 20);
        JLabel lbl_level = new JLabel(level);
        lbl_level.setBounds(140, 60, 100, 20);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.add(lblname); panel.add(lbladdress); panel.add(lbllevel);
        panel.add(lbl_name); panel.add(lbl_address); panel.add(lbl_level);
        
        frame = new JFrame("Registred Data");
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    public static void main(String[] args) {
        FormDisplay def = new FormDisplay();
        def.display();
    }
}