package com.examples;

public class RmSpecialCh {

	public static void main(String[] args) {
		String str = "Hi! @Home11";
		System.out.println(str.replaceAll("[^a-zA-Z0-9\\s]", "")); // remove special chars
		
		String str1 = "Hello World";
		System.out.println(str1.replaceAll("[a-z]", "")); // removes lower cases
		
		String str2 = "Hello World";
		System.out.println(str2.replaceAll("[A-Z]", "")); // removes upper cases

		String str3 = "123a";
		for(char c : str3.toCharArray())		
		if(!Character.isDigit(c))
			System.out.println("False");
		
	}

}
