package com.scu.csen160.Refresher04.Arrays.arrays;

import java.util.Arrays;

public class ArraySort {
	public static void main(String[] args) {
		int[] myInts= {10,9,8,7,6,5,4,3,2,1};
		
		Arrays.sort(myInts);
		
		for (int i=0;i<myInts.length;i++)
			System.out.println(""+myInts[i]+", ");
	}
}