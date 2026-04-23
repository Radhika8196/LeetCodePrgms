package com.examples;

import java.util.HashMap;

public class MostFreqStr {

	public static void main(String[] args) {

		int a[] = {2,3,6,1,3,6,2,6};
		  int key = 0, max = 0;
		 
		  HashMap<Integer,Integer> hm = new HashMap<>();
		  
		  
			for(int i : a)
			{ 
				max = 0;
				hm.put(i, hm.getOrDefault(i,0) + 1);
				if(hm.get(i) > max)
				{
					max = hm.get(i);
					key = i;
				}
	
			}
			  
			System.out.println(hm);
			System.out.println("key"+key);
	
	}

}
