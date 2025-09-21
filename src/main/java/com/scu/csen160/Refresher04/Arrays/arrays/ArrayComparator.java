package com.scu.csen160.Refresher04.Arrays.arrays;

import java.util.Arrays;

import com.scu.csen160.Refresher04.Arrays.arrays.helper.Something;

public class ArrayComparator {
	public static void main(String[] args) {
		Something[] mySome=new Something[10];
		
		for (int i=0;i<mySome.length;i++)
			mySome[i]=new Something((int)(Math.random()*100));
		
		// print
		for (int i=0;i<mySome.length;i++)
			System.out.println("Before: "+mySome[i].getNumber());
		System.out.println();
		
		Arrays.sort(mySome);
		
		// print
		for (int i=0;i<mySome.length;i++)
			System.out.println("After: "+mySome[i].getNumber());
	}
}
