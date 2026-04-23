package com.examples;

import java.util.HashMap;

public class MostFreqEle {

	public static void main(String[] args) {

		String s[] = {"hello", "world", "monday", "monday", "sunday", "monday", "hello", "hello", "hello", "world"};
		String reqKey = null;
		int max = 0;

		HashMap<String,Integer> hm = new HashMap<>();


		for(String st : s)
		{ 
			max = 0;
			hm.put(st, hm.getOrDefault(st,0) + 1);	
		}
		
		HashMap<String,Integer> hm2 = new HashMap<>();
		hm2.putAll(hm);
		
		System.out.println("hm2-->" +hm2);

		
		System.out.println("hm.keySet--->" +hm.keySet());
		System.out.println("hm.values--->" +hm.values());

		
		for(String st2: hm.keySet())
			if(max<hm.get(st2))
			{
			max = hm.get(st2);
			reqKey = st2;
			}

		
			System.out.println("hm-->"+hm);
			System.out.println("reqKey-->"+ reqKey);
		}
	}