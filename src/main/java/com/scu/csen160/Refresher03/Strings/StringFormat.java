package com.scu.csen160.Refresher03.Strings;

public class StringFormat {
	public static void main(String[] args) {
		double val1 = 10.5678; int val2 = 15;
		String s = String.format("Value is = %f\n", val1);
		System.out.println(s);
		
		String s1 = String.format("Val 1 = %f, Val 2 = %d\n", val1, val2);
		System.out.println(s1);  
		System.out.format("Val 1 = %f, Val 2 = %d\n", val1, val2);
		
		float val11 = 10.567800f;
		int   val22 = 15;

		//String.format("val1 = %d, val2 = %f\n", val1, val2); 
		//String.format("val1 = %f, val2 = %d  %c\n", val1, val2); 
		//String.format("val1 = , val2 = \n", val1, val2);

		String s2 = String.format("val1 = %10.2f\n", val1);
		System.out.println(s2); 
	}
}