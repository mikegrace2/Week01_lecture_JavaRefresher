package com.scu.csen160.Refresher04.Arrays.arrays;

import com.scu.csen160.Refresher04.Arrays.arrays.helper.Something;

public class ArrayCloneObjects {

	public static void main(String[] args) {
		Object[] myObjs=new Object[10];

		for (int i=0;i<myObjs.length;i++) {
			Something myTempSome=new Something(i);
			myObjs[i]=myTempSome;
		}
		
		Object[] myObjsClone = myObjs.clone();
		
		for (int i=0;i<myObjs.length;i++) {
			int myObjsHash=System.identityHashCode(myObjs[i]);
			int myObjsCloneHash=System.identityHashCode(myObjsClone[i]);
			System.out.println("Orig: "+myObjsHash+" == "+myObjsCloneHash);
			
			if (myObjsHash != myObjsCloneHash) {
				System.err.println("ERROR!");
				return;
			}
		}
	}
}