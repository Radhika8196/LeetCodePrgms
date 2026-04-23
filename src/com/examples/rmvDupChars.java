package com.examples;

import java.util.LinkedHashSet;
import java.util.Set;

public class rmvDupChars{  // used LinkedHashSet for uniqueness, order of insertion

	public static void main(String[] args) {

		String str = "programming";
		
		char[] ch = str.toCharArray();
		
	
		Set<Character> set = new LinkedHashSet<>();
		for (char c : ch) {
		    set.add(c);
		}
		
		System.out.println(set);
		
		StringBuffer sb = new StringBuffer();
		for(char ch1 : set)
		{
			sb.append(ch1);
		}
		System.out.println(sb.toString());

		
	}

}
