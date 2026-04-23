package com.examples;

public class removeSpaces {

	public static void main(String[] args) {
		
		String str = "Keep it simple";
		
		System.out.println(str.split(" ").length);

				
		String s = " J a v a ";
		
		System.out.println(s.replaceAll(" ", ""));
		
		System.out.println(s.trim());

		
	}

}
