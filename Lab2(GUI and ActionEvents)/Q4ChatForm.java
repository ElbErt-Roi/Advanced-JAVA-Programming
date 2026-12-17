/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

/**
 *
 * @author AlbErt
 */
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.border.Border;

public class Q4ChatForm implements ActionListener{
    JLabel lbl1;
    JTextArea txt1;
    JTextField txtf;
    JButton btn1, btn2;
    JMenu m1, m2, m3, m4;
    JMenuItem m11, m12, m13, m21, m22;
    JMenuBar mb;
    File file;
    JFrame frame;
    JPanel panel;
    
    void chat(){
       lbl1 = new JLabel("Enter chat: ");
       txtf = new JTextField(10);
       txt1 = new JTextArea();
       txt1.setEditable(false);
       txt1.setForeground(java.awt.Color.BLUE);
       
       btn1 = new JButton("Send");
       btn1.addActionListener(this);
       btn2 = new JButton("Reset");
       btn2.addActionListener(this);
       
       mb = new JMenuBar();
       m1 = new JMenu("File");
       m2 = new JMenu("View");
       m3 = new JMenu("Setting");
       m4 = new JMenu("Help");
       
       mb.add(m1); mb.add(m2); mb.add(m3); mb.add(m4);
       
       m11 = new JMenuItem("Open");
       m11.addActionListener(this);
       m12 = new JMenuItem("Save as");
       m12.addActionListener(this);
       m13 = new JMenuItem("Close");
       m13.addActionListener(this);
       m1.add(m11); m1.add(m12); m1.add(m13);
       
       m21 = new JMenuItem("Standard View");
       m22 = new JMenuItem("User Setting");
       m2.add(m21); m2.add(m22);
       
       panel = new JPanel();
       Border bd = BorderFactory.createEmptyBorder(5, 5, 5, 5);
       panel.setBorder(bd);
       panel.setBorder(BorderFactory.createTitledBorder("Chat"));
       
       panel.add(lbl1);
       panel.add(txtf);
       panel.add(btn1); panel.add(btn2);
       
       frame = new JFrame("Chat box");
       frame.add(txt1, BorderLayout.CENTER); frame.add(panel, BorderLayout.SOUTH); frame.add(mb, BorderLayout.NORTH);
       frame.setSize(500, 300);
       frame.setLocationRelativeTo(null);
       frame.setVisible(true);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource().equals(btn1)){
            txt1.append(""+txtf.getText()+"\n");
            txtf.setText("");
        }else if(e.getSource().equals(btn2)){
            txtf.setText("");
        }
        
        if(e.getSource().equals(m11)){
            JFileChooser chooser = new JFileChooser();
            chooser.showOpenDialog(frame);
        }else if(e.getSource().equals(m12)){
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showSaveDialog(frame);
            if(option == JFileChooser.APPROVE_OPTION){
                file = fileChooser.getSelectedFile();
                create();
            }
        }else if(e.getSource().equals(m13)){
            System.exit(0);
        }
    }
    
    //create new file
    public void create(){
        if(!file.exists()){
            try{
                file.createNewFile();
            }catch(Exception e){
                System.out.println("Exception: "+e);
            }
        }else{
            JOptionPane.showMessageDialog(frame, "File already exists");
        }
    }
    public static void main(String[] args) {
        Q4ChatForm  cb = new Q4ChatForm ();
        cb.chat();
    }
}
