package com.examples;

public class revEachWord {

	public static void main(String[] args) {
		
		String str = "Hello World";
		
		String[] strArr = str.split(" ");
		StringBuffer sb = new StringBuffer();

		for(String s : strArr)
		{
				
			for(int i=s.length()-1;i>=0;i--)
			{
			sb.append(s.charAt(i));
			}
			sb.append(" ");

		}
		
		System.out.println(sb.toString());
	}

}
