package com.scu.csen160.Refresher02.InputMathRandom.random;

import java.util.Random;

public class Randoms {
	public static int getRandomNumber_Math(int min, int max) {
		return (int)( Math.random() * (max-min) ) + min;
	}
	
	public static int getRandomNumber_Util(int min, int max) {
		return new Random().nextInt(max - min) + min;
	}
	
	public static void main(String[] args) {
		// java.util.random
		for (int i=0;i<10;i++) {
			int myRInt=Randoms.getRandomNumber_Util(10, 40);
			System.out.println("Random int = "+myRInt);
		}
		
		// Math.random
		for (int i=0;i<10;i++) {
			int res=Randoms.getRandomNumber_Math(10, 40);
			System.out.println("Randoms between 10 and 40 = "+ res);
		}
	}
}