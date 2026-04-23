package com.examples;
import java.util.*;
public class parsingStr {

	public static void main(String[] args) {
		String org = "user=admin&name=user&roleid=123&dev=user&user=1";
		String[] str = org.split("&");
		HashMap<String, Integer> hm = new LinkedHashMap<>();
		String[] a;
		int flag = 0;
		
		for(String s : str)
		{
			a = s.split("=");
			hm.put(a[0], hm.getOrDefault(a[0],0)+1);
		}
		
		for(String s1 : hm.keySet())
		{
			if(hm.get(s1)>1)
			{
				System.out.println(s1);
				flag = 1;
			}
		}
		
		if(flag==0)
			System.out.println("no duplicates");
		
	}

}
