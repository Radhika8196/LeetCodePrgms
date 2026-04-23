package com.examples;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class NonRepeatedEle {
	public static void main(String[] args) {

	/* Java program – input array was given [1,1,2,2,3,4,5,5,6,6],	Output – [3,4] */
		
	 int a[] = {1,1,2,2,3,4,5,5,6,6};
	List<Integer> b = new ArrayList<>();
	
	 HashMap<Integer, Integer> hm = new HashMap<>();
	 
	 for(int i : a)
	 {
		 hm.put(i, hm.getOrDefault(i, 0)+1);
	 }
	 
	 for( int j : hm.keySet())
	 {

		 if(hm.get(j)==1)
		 {
			 b.add(j);
		 }
	 }
	 
	 System.out.println("hm-->" +hm);
	 System.out.println("b-->" +b);

}
}