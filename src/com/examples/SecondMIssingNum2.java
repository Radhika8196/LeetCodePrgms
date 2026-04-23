package com.examples;

import java.util.HashSet;

public class SecondMIssingNum2 {

	public static void main(String[] args) {

		int[] a = new int[]{1,3,5,7,9};
		int count = 0, requiredNum = 0, num = 1;

		HashSet<Integer> hm = new HashSet<>();
		
		for(int i : a)
		{
			hm.add(i);
			
		}
		System.out.println(hm);

		while(count<2)
		{
			if(!hm.contains(num))
			{
				count++;
			}
			
				if(count == 2)
					requiredNum = num;
			
			num++;
		}
		System.out.println(requiredNum);

	}

}
