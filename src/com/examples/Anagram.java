package com.examples;
import java.util.*;
public class Anagram {

	public static void main(String[] args) {

		String s1 = "aabbcc";
		String s2= "aabbc1";

		HashMap<Character, Integer> hm = new HashMap<>();

		if(s1.strip().length()!=s2.strip().length())
		{
			System.out.println("Starting it self, Not Anagram");

		}
		else
		{
			for(int i =0;i<s1.length();i++)				
			{
				hm.put(s1.charAt(i), hm.getOrDefault(s1.charAt(i), 0)+1);

//			}
			System.out.println("before"+hm);


//			for(int j =0;j<s2.length();j++)	
//			{
//				if(!hm.containsKey(s2.charAt(j)))
				{
					hm.put(s2.charAt(i),hm.getOrDefault(s2.charAt(i), 0)-1);

				}
			}

			System.out.println("after " + hm);

			int flag=0;
			for(char ch: hm.keySet())
			{
				if(hm.get(ch)!=0)
				{
					System.out.println("Not Anagram");
					flag=1;
					break;
				}

			}
					if(flag==0)
					System.out.println("Anagram");
			

		}
	}
}




