package com.examples;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class FirstNonRepCh {
	
	public static void main(String[] args)
	{
		
	String st = "stress";
	
		HashMap<Character, Integer> hm = new LinkedHashMap<>();
		
		
		for(char ch : st.toCharArray())
		{
			hm.put(ch, hm.getOrDefault(ch,0)+1);
			
		}
		
		
		for(char c: hm.keySet())
		{
			if(hm.get(c)==1)
			{
				System.out.println("the first non rep ch is: " +c);
				break;
			}
		}
	}

}
