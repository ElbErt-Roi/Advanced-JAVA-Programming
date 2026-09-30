/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AlbErt
 */
import javax.swing.JOptionPane;
public class ConfirmDialog {
    public static void main(String[]args){
    
    String name = JOptionPane.showInputDialog(null,"What is your Name ? ");
    int Choice = JOptionPane.showConfirmDialog(null,"Do you like Football ?,"+name+" ");
    switch(Choice){
        case JOptionPane.YES_OPTION:
            JOptionPane.showMessageDialog(null, "Of Course, Who Don't Like Football");
            break;
        case JOptionPane.NO_OPTION:
            JOptionPane.showMessageDialog(null, "OK!! YOU SHOULD TRY WITH DIFFRENT GAME ");
            break;
         case JOptionPane.CANCEL_OPTION:
            JOptionPane.showMessageDialog(null, "----YOU SHOULD HAVE ANSWERED THE QUESTION ");

           
    }
    System.exit(0);
    }
}
