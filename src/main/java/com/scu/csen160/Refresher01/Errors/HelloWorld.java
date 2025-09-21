package com.scu.csen160.Refresher01.Errors;

/* Program with errors */
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel; 

public class HelloWorld {
  public static void main(String[] args) {
    JFrame frame = new JFrame("My First Program");
    frame.getContentPane().add(new JLabel(new ImageIcon("blimp.jpg")));
    frame.pack();
    frame.setVisible(true);
  }
}