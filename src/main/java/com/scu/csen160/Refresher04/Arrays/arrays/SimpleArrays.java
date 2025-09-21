package com.scu.csen160.Refresher04.Arrays.arrays;

import java.awt.Point;

public class SimpleArrays {
	public static Object[] calculate() {
		Object[] myReturnValues=new Object[5];
		
		myReturnValues[0]=new NullPointerException();
		myReturnValues[1]=new StringBuffer();
		myReturnValues[2]=10000;
		myReturnValues[3]=Math.PI;
		myReturnValues[4]=new Point(10,20);
		
		return myReturnValues;
	}
	
	public static void printOneDimArray(int[] arrayInts) {
		if(arrayInts == null || arrayInts.length==0)
			return;
		
		System.out.println("Int array: ");
		for (int i=0;i<arrayInts.length;i++) {
			System.out.println(""+arrayInts[i]+", ");
		}
	}

	public static void main(String[] args) {
		final int LENGTH = 10;
		int[] myNumbers=new int[LENGTH];

		// init element by element
		for (int i=0;i<LENGTH;i++)
			myNumbers[i]=i;

		// print
		SimpleArrays.printOneDimArray(myNumbers);

		// init while creating
		int[] myNumbers2= {1,2,3,4,5,6,7,8,9,10};
		
		// print
		SimpleArrays.printOneDimArray(myNumbers2);
	}
}