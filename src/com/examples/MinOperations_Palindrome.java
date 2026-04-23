package com.examples;

public class MinOperations_Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MinimumOperationsPalindrome("0100101");

	}

	
	static void MinimumOperationsPalindrome(String S)
	{
		
//		StringBuilder reversedString = new StringBuilder(S);
     
//        reversedString.reverse();
		
		
		char[] chAct = S.toCharArray();
		System.out.println(chAct);
		
		char[] chRev = new char[chAct.length];

		int j = 0;
		for(int i = chAct.length-1; i>=0;i--)
		{
			chRev[j] = chAct[i];
			j++;
		}
		
		 System.out.println(chRev);

		
		
	}
}
