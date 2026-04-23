package com.examples;

public class ReverseWords {

	public static void main(String[] args) {

		String S1 = "I love Java";
		
		String[] arrStr = S1.split(" ");
		

		StringBuffer S2 = new StringBuffer();
		
		for(int i = arrStr.length-1 ; i >= 0 ; i-- )
		{

			S2.append(arrStr[i]);
			S2.append(" ");
		}
		
		System.out.println(S1);

		System.out.println(S2.toString());

	}
}

