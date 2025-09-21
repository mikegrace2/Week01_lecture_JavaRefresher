package com.scu.csen160.Refresher02.InputMathRandom.random;

import java.util.*;

public class BreakDemo {
  public static void main(String[] args) {   
    int number, x = 10, y = 50;
      for (int i = 0; i < 50; i++) {
        Random r = new Random();   
        number = r.nextInt(11); 
        System.out.println(number);
        if (number == 5)
          break;
      }
   }
}