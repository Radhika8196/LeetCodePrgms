package com.examples;

import java.util.LinkedHashMap;

public class SecondMIssingNum1 {

	public static void main(String[] args) {

		int[] a = new int[]{1,3,5,7,9};
		int temp = 0, requiredNum = 0;

		LinkedHashMap<Integer, Integer> hm = new LinkedHashMap<>();
		
		for(int i = 1;i<=10;i++)
		{
			hm.put(i, 0);
		}
	
		System.out.println(hm);

		for(int j : a)
		{
			
			hm.replace(j, 1);
		}
			System.out.println(hm);

			for(int k : hm.keySet())
			{
			if(hm.get(k) == 0 && temp < 2)
			{
				temp ++;
				requiredNum = k;
			}
		}
		System.out.println(requiredNum);
		
	}

}
