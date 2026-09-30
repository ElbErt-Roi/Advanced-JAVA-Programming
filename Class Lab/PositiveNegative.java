/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.awt.event.*;
import javax.swing.*;

public class PositiveNegative implements ActionListener {
    JLabel lblnum,lblresult;
    JTextField txtnum;
    JButton btncheck;
    JFrame frame;
    JPanel panel;
    void createForm(){
        lblnum=new JLabel("Enter a number:");
        lblresult= new JLabel();
        txtnum = new JTextField(10);
        
        btncheck=new JButton("Check");
        btncheck.addActionListener(this);
        
        lblnum.setBounds(80, 40, 120, 20);
        txtnum.setBounds(200, 40, 120, 20);
        btncheck.setBounds(150, 80, 120, 20);
        lblresult.setBounds(150, 120, 200, 20);
        
        panel=new JPanel();
        panel.setLayout(null);
        panel.add(lblnum);
        panel.add(txtnum);
        panel.add(btncheck);
        panel.add(lblresult);
        
        frame=new JFrame("Checking the number");
        frame.add(panel);
        frame.setSize(400,250);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource().equals(btncheck)){
            int a=Integer.parseInt(txtnum.getText());
            if(a>0)
                lblresult.setText("It is a positive number:");
            else
                lblresult.setText("It is a negative number:");
        }
    }
    public static void main(String[] args){
     PositiveNegative chk=new PositiveNegative();
        chk.createForm();
    }
    
}
