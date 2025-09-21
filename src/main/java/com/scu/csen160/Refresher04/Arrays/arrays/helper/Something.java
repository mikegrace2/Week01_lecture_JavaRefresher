package com.scu.csen160.Refresher04.Arrays.arrays.helper;

public class Something implements Comparable<Something>{
	public int number;
	
	public Something() {
		this.number=-1;
	}
	
	public Something(int number) {
		this.number=number;
	}
	
	public int getNumber() {
		return this.number;
	}
	
	@Override
	public int compareTo(Something o) {
		return Integer.compare(this.getNumber(),  o.getNumber());
	}
}
