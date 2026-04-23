package com.examples;

import java.util.HashMap;


class UniqueArrEle {

	public static void main(String[] args) {
		int a[] = {2,3,6,1,3,6,2};
		  int key = 0;
		 
		  HashMap<Integer,Integer> hm = new HashMap<>();
		  
		  
			for(int i : a)
			{
				hm.put(i, hm.getOrDefault(i,0) + 1);
				if(hm.get(i)==1)
				{
					key = i;
				}
	
			}
			  
			System.out.println(hm);
			System.out.println("key = "+key);
		
	}

}
