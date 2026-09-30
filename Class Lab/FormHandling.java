

import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class FormHandling implements ActionListener{
    JButton btnsend, btnreset, btnresettxtara;
    JLabel lbla;
    JTextArea txtara;
    JTextField txtmsg;
    JFrame frame;
    JPanel panel;
    
    public void chatBox(){
        lbla = new JLabel("Enter Message: ");
        txtmsg = new JTextField(10);
        
        btnsend = new JButton("Send");
        btnsend.addActionListener(this);
        btnreset = new JButton("Reset");
        btnreset.addActionListener(this);
        btnresettxtara = new JButton("Clear Chat");
        btnresettxtara.addActionListener(this);
                
        panel = new JPanel();
        panel.add(lbla);
        panel.add(txtmsg);
        panel.add(btnsend); panel.add(btnreset); panel.add(btnresettxtara);
        
        //border setting using javax.swing.border.Border
        Border  blackline = BorderFactory.createEmptyBorder(5,5,5,5);  //create an object of BorderFactory with dimensions defined as arguments
        panel.setBorder(blackline); //set border in the panel
        panel.setBorder(BorderFactory.createTitledBorder("Chat")); //set TITLE at the border as a legend in the web forms
        
        txtara = new JTextArea();
        txtara.setEditable(false); //makes the textareas contents uneditable (read only)
        txtara.setLineWrap(true); //allows the texts to wrap when it outreaches the windows width
        txtara.setForeground(java.awt.Color.blue); //sets textcolor in the  text area
        
        //setting custom font style in the textarea
        Font font = new Font("poppins", Font.BOLD, 18); // parameters include new Font(font name, font style, size)
        txtara.setFont(font); //define where to include the custom font 
        
        frame = new JFrame();
        frame.setTitle("Message Box");
        frame.setSize(500, 400);
        
        //applied BorderLayout layout which have 5 spaces i.e. EAST, WEST, NORTH, SOUTH, and CENTER 
        frame.getContentPane().add(BorderLayout.CENTER, txtara);
        frame.getContentPane().add(BorderLayout.SOUTH, panel);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
                
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        
        //sends chat to the textarea
        if(e.getSource().equals(btnsend)){
            if(txtmsg.getText().length() > 0){
                txtara.append(" "+txtmsg.getText()+"\n");
                txtmsg.setText("");
            }
        }
        
        //resets words written in the textfield
        else if(e.getSource().equals(btnreset)){
            txtmsg.setText("");
        }
        
        //resets the textarea content
        else if(e.getSource().equals(btnresettxtara)){
            txtara.setText("");
        }
    }
    
    public static void main(String[] args) {
        FormHandling fh = new FormHandling();
        fh.chatBox();
    }
}
