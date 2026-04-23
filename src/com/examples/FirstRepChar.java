package com.examples;

import java.util.HashMap;
public class FirstRepChar {

public static void main(String[] args) {

		String str = "applel";
		
		char[] ch = str.toCharArray();
		
		// without hashmap
		int flag = 0;
		for(int i = 0;i<ch.length;i++)
		{
			for(int j = i+1;j<ch.length;j++)
			{
			if(ch[i]==ch[j])
			{
				System.out.println("first duplciated/repeating char: " +ch[i]);
				 flag = 1;
				break;
			
			}
			if(flag==1)
				break;
			}
		}
		
		// with hashmap
		
		HashMap<Character, Integer> hm = new HashMap<>();
		
		for(char c : ch)
		{
			if(!hm.containsKey(c))
			{
				hm.put(c, hm.getOrDefault(c,0)+1);
			
				
			}
			else
		
		if(hm.containsKey(c))
		{
			System.out.println(c);
		
			break;
		}
	}
}

}


