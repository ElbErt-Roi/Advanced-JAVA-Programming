/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AlbErt
 */
import javax.swing.JOptionPane;
public class DialogNum {
    public static void main(String[]args){
        String num1, num2,num3;
        int a,b,c , greatest;
        num1= JOptionPane.showInputDialog("Enter First Number:");
         num2= JOptionPane.showInputDialog("Enter Second Number:");
          num3= JOptionPane.showInputDialog("Enter Third Number:");
          
          a= Integer.parseInt(num1);
           b= Integer.parseInt(num2);
            c= Integer.parseInt(num3);
            
            if(a>b && b>c) greatest=a;
            else if (b>c && b>a) greatest=b;
            else greatest=c;
            JOptionPane.showMessageDialog(null, "Greatest Number is : " +greatest);
            System.exit(0);
    } 
}
