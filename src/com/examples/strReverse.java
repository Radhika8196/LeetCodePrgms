package com.examples;

public class strReverse {

	public static void main(String[] args) {

		
			String str = "Java";
		    String reversed = "";
			
			// With Reverse() method
			StringBuffer sb = new StringBuffer(str);
			System.out.println("With Reverse method:" + sb.reverse());
			
			// Without Reverse() method...just printing
			
			for(int i=str.length()-1;i>=0;i--)
			{
				
				reversed = reversed + str.charAt(i);

			}
			
			System.out.println("1. Without Reverse method: " +reversed);

					
			
			// Without Reverse() method...storing as a new str
			
			String str1 = "Selenium";

			
			char[] ch = str1.toCharArray();
			
			StringBuffer sb1 = new StringBuffer();

			
			for(int i=ch.length-1;i>=0;i--)
			{
				
				sb1.append(ch[i]);  // or sb1.append(str.charAt(i)) ....without charArray
			
			}
			
			
			System.out.println("2. Without Reverse method: " + sb1.toString());

		
	}

}
