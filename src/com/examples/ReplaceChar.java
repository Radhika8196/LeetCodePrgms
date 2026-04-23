package com.examples;

public class ReplaceChar {

	public static void main(String[] args) {
		String s = "apple";
		
		char[] ch = s.toCharArray();
		char old='p', rep='z';
		
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]==old)
			{
				ch[i]=rep;
			}
		}
		
		System.out.println(ch);
		
		int[] a = new int[] {1,2,3,4,5};
		
		System.out.println(a);

	}

}
