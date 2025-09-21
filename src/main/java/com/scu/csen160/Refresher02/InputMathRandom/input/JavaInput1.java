package com.scu.csen160.Refresher02.InputMathRandom.input;

import java.util.Scanner;

public class JavaInput1 {
  public static void main(String[] args) {
    // Create a Scanner object
    Scanner myObj = new Scanner(System.in); 
    System.out.println("Enter username: ");

    String userName = myObj.nextLine(); 
    
    System.out.println("Enter id: ");
    int id = myObj.nextInt();
    System.out.println("Username is: " + userName);
    System.out.println("Username id: " + id);
  }
}