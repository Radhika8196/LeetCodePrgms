package com.examples;

import java.util.*;

public class CountWords {

	public static void main(String[] args) {
		

	
				String str = "cat dog cat";
				
				String[] s = str.split(" ");
				
			// with hashmap
				
				HashMap<String, Integer> hm = new HashMap<>();
				
				for(String ch: s)
					hm.put(ch, hm.getOrDefault(ch, 0)+1);
					
				for(Map.Entry<String, Integer> m : hm.entrySet())
				{
					System.out.println(m.getKey() + "-->" + m.getValue());
					
				}
				
				Iterator it = hm.entrySet().iterator();
				
				while(it.hasNext())
				{
					System.out.println(it.next());
				
				}
				System.out.println(hm.entrySet());
				
				System.out.println(hm);
			


	}

}
