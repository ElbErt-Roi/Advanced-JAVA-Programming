/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.awt.event.*;
import javax.swing.*;

public class LargestNumber implements ActionListener {
    JLabel lblnum1,lblnum2 ,lblnum3 ,lblresult;
    JTextField txtnum1, txtnum2, txtnum3;
    JButton btncheck;
    JFrame frame;
    JPanel panel;
    void createForm(){
        lblnum1=new JLabel("Enter First Number:");
        txtnum1 = new JTextField(10);
        
         lblnum2=new JLabel("Enter Second  Number:");
        txtnum2 = new JTextField(10);
        
        lblnum3=new JLabel("Enter Third Number:");
        lblresult= new JLabel();
        txtnum3 = new JTextField(10);
        
        btncheck=new JButton("Check");
        btncheck.addActionListener(this);
        
        lblnum1.setBounds(80, 40, 120, 20);
        txtnum1.setBounds(200, 40, 120, 20);
        
         lblnum2.setBounds(80, 70, 120, 20);
        txtnum2.setBounds(200, 70, 120, 20);
        
         lblnum3.setBounds(80, 100, 120, 20);
        txtnum3.setBounds(200, 100, 120, 20);
        
        btncheck.setBounds(200, 130, 120, 20);
        lblresult.setBounds(120, 180, 200, 20);
        
        panel=new JPanel();
        panel.setLayout(null);
        panel.add(lblnum1);
        panel.add(txtnum1);
          panel.add(lblnum2);
        panel.add(txtnum2);
          panel.add(lblnum3);
        panel.add(txtnum3);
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
            int a=Integer.parseInt(txtnum1.getText());
            int b=Integer.parseInt(txtnum2.getText());
            int c=Integer.parseInt(txtnum3.getText());
            if(a>b && a>c)
                lblresult.setText( a+" is Lagest Number:");
            else if(b>a && b>c)
                lblresult.setText(b+" is Lagest Number:");
            else
                lblresult.setText(c+" is Lagest Number:");
        }
    }
    public static void main(String[] args){
      LargestNumber chk=new LargestNumber();
        chk.createForm();
    }
    
}
