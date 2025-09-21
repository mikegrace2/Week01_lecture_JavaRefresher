package com.scu.csen160.Refresher04.Arrays.arrays;

public class MultiDim {
	public static void print2DArray(int[][] myArAr) {
		System.out.print("Array: ");
		for (int line=0;line<myArAr.length;line++) {
			System.out.println();
			for(int column=0;column<myArAr[line].length;column++) {
				System.out.print(""+myArAr[line][column]+", ");
			}
		}
	}
	
	
	public static void main(String[] args) {
		int[][] myArAr=new int[3][3];
		
		for (int line=0;line<myArAr.length;line++)
			for(int column=0;column<myArAr[line].length;column++)
				myArAr[line][column]=line+column;
		
		MultiDim.print2DArray(myArAr);
	}
}
