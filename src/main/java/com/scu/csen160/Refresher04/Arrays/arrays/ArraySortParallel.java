package com.scu.csen160.Refresher04.Arrays.arrays;

import java.util.Arrays;

public class ArraySortParallel {
	public static void main(String[] args) {
		double[] doubleArr1=new double[100000000];
		for (int i=0;i<doubleArr1.length;i++)
			doubleArr1[i]=Math.random();
		
		double[] doubleArr2=doubleArr1.clone();
		
		{
			long start1=System.currentTimeMillis();
			Arrays.sort(doubleArr1);
			long end1=System.currentTimeMillis();
			System.out.println("Time standard sort: "+(end1-start1));
		}
		
		{
			long start2=System.currentTimeMillis();
			Arrays.parallelSort(doubleArr2);
			System.out.println("Time parallel sort: "+(System.currentTimeMillis()-start2));
		}
	}
}