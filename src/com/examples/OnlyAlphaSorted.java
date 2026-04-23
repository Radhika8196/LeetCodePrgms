package com.examples;

import java.util.Arrays;
import java.util.TreeSet;

public class OnlyAlphaSorted {

	public static void main(String[] args) {
		String S1 = "37&£*\"$%fauQosb)shsi";	
		String S = S1.toLowerCase();
		System.out.println("s-->"+S);

		String finalStr = onlyAlphaSortedStr(S);
		System.out.println(finalStr);
		
	}

	private static String onlyAlphaSortedStr(String S) {
		
		char[] ch = S.toCharArray();
		Arrays.sort(ch);                
		
		System.out.println(ch);
		
		TreeSet<Character> st = new TreeSet<>(); // to remove duplicates
		for(char c1 : ch)
			st.add(c1);
		
		StringBuffer sb = new StringBuffer();		 // to convert back to string
		for(char c2 : st)
			if(Character.isAlphabetic(c2))
			{
				sb.append(c2);
				
			}
	

		String  customString = sb.toString();
		return customString;
		
	}

}
