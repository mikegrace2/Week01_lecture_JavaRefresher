package com.scu.csen160.Refresher02.InputMathRandom.input;

import java.util.Scanner;

public class JavaInput3 {
  public static void main(String[] args) {
    // Create a Scanner object
    Scanner myObj = new Scanner(System.in);
   
    System.out.print("Enter your name: ");
    String name=myObj.nextLine();
    
    System.out.print("Enter your id: ");
    int id=myObj.nextInt();
    
    System.out.println("name="+name+" id="+id);
  }
}