package com.scu.csen160.Refresher02.InputMathRandom.input;

import java.util.Scanner;

public class JavaInput2 {
  public static void main(String[] args) {
    // Create a Scanner object
    Scanner myObj = new Scanner(System.in);
    
    String s1="hello";
    String s2="hello";
    if (s1.compareTo(s2)==0)
    	System.out.println("SAME");
    else
    	System.out.println("NOT");

    
    String str1 = new String("How now brown cow?");
    String str2 = new String("How now brown cow?");
    if (str1.equals(str2))
    	System.out.println("true");
    else
    	System.out.println("NOT");    
    
    if (str1==str2)
    	System.out.println("true");
    else
    	System.out.println("NOT");
  }
}