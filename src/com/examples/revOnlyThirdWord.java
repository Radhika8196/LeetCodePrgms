package com.examples;

public class revOnlyThirdWord {

	public static void main(String[] args) {
		String str = "I love Java coding";
	
		String[] strArr = str.split(" ");
		
		StringBuffer sb = new StringBuffer();
		
		System.out.println(strArr.length);
		for(int i = 0; i<strArr.length;i++)
			System.out.println(strArr[i].length());

		
		for(int i = 0; i<strArr.length;i++)
		{
			if(i==2)
			{
				for(int j = strArr[2].length()-1;j>=0;j--)
				sb.append(strArr[2].charAt(j));
			}
			else
			sb.append(strArr[i]);
			
			sb.append(" ");
		}
		
		System.out.println(sb.toString());
		
	}

}
