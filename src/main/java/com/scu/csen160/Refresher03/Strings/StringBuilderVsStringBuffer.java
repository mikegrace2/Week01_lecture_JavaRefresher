package com.scu.csen160.Refresher03.Strings;

public class StringBuilderVsStringBuffer {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("warts");
		sb.reverse();    	// sb contains "straw"
		sb.length(); 		// returns 5
		sb.charAt(3); 		// returns 'a'
		sb.insert(0, 'l'); 	// sb contains "lstraw"
		sb.insert(1, 'a');  // sb contains "lastraw"
		sb.insert(2, 's');  // sb contains "lasstraw"
		sb.insert(3, 't'); 	// sb contains "laststraw"
		sb.insert(4, ' ');  // sb contains "last straw"
		sb.indexOf("raw"); 	// returns 7
		sb.delete(1, 8); 	// sb contains "law"
		sb.append("gfsdhfgsdjhf");
		sb.append(64532);

		double n1 = -85.6, n2 = 70.4;

		System.out.format("The larger of %.2f and %.2f is %.2f\n",n1,n2,+Math.max(n1, n2));
		System.out.format("The smaller of %.2f and %.2f is %.2f\n",n1,n2,+Math.min(n1, n2));
		System.out.format("The value of %.2f raised to the power of 5 is %.2f\n",n2,+Math.pow(n2, 5));
		System.out.format("abs(%.2f) = %.2f\n", n1, +Math.abs(n1));
		System.out.format("floor(%.2f) = %.2f\n", n1, +Math.floor(n1));
	}
}