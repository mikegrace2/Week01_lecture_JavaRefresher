package com.scu.csen160.Refresher04.Arrays.arrays;

public class ArrayClone {
	public static void main(String[] args) {
		int[] myInts = {1,4,5,6,7,8,9,10};
		int[] myIntsClone = myInts.clone();
		
		for (int i=0;i<myInts.length;i++) {
			if (myInts[i] != myIntsClone[i]) {
				System.err.println("ERROR!");
				return;
			}
		}
		System.out.println("Perfect array copy :)");
	}
}
