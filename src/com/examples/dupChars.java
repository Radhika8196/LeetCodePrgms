package com.examples;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class dupChars {

	public static void main(String[] args) {
		
		String st = "tests";
		char ch, k = 0;
		int max = 0;
		HashMap<Character, Integer> hm = new HashMap<>();
		
		for(int i = 0;i<st.length();i++)
		{
			ch = st.charAt(i);
					
			hm.put(st.charAt(i), hm.getOrDefault(ch, 0)+1);
			
			if(max<hm.get(ch))
			{
				max = hm.get(ch);
				k = ch;
			}
		}
		
		System.out.println(hm);
		System.out.println(k);
	
	//for(char key : hm.keySet()) 
	for(Entry<Character, Integer> set : hm.entrySet())
	{
			
		if(hm.get(set.getKey())>1)
			System.out.println(set.getKey());
	}
		
	}

}
