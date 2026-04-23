package com.examples;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class CharCount {

	public static void main(String[] args) {
		String str = "aabbc";
		
	// with hashmap
		
		HashMap<Character, Integer> hm = new HashMap<>();
		
		for(char ch: str.toCharArray())
			hm.put(ch, hm.getOrDefault(ch, 0)+1);
			
		for(Map.Entry<Character, Integer> m : hm.entrySet())
		{
			System.out.println(m.getKey() + "-->" + m.getValue());
			
		}
		
		Iterator it = hm.entrySet().iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		
		}
		System.out.println(	 hm.entrySet());
		
		System.out.println(	hm);
	

	
	
	// without hashmap
	
	char[] chArr = str.toCharArray();
	int c = 0;
	for(int i= 0;i< chArr.length;i++)
	{
		c = 1;
		if(chArr[i] == '0')
			continue;
		
		for(int j = i+1;j< chArr.length;j++)
		{
			if(chArr[i]==chArr[j])
			{
				++c;
				chArr[j] = '0';
			}
		}
		
		System.out.println(chArr[i]+"--->"+c);
		
	}
	
}
}
