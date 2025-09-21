package com.scu.csen160.Refresher04.Arrays.arrays;

public class ThreeDimArray {
	public static void print3DArray(int[][][] myArAr) {
		System.out.println("3Dim Array: ");
		for (int i=0;i<myArAr.length;i++) {
			for (int j=0;j<myArAr[i].length;j++) {
				for (int k=0;k<myArAr[i][j].length;k++) {
					System.out.print(""+myArAr[i][j][k]+", ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}
	

	public static void main(String[] args) {
		int[][][] myArAr=new int[3][3][3];
		
		for (int i=0;i<myArAr.length;i++)
			for (int j=0;j<myArAr[i].length;j++)
				for (int k=0;k<myArAr[i][j].length;k++)
					myArAr[i][j][k]=i+j+k;
		
		ThreeDimArray.print3DArray(myArAr);
	}
}
