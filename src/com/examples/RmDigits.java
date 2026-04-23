package com.examples;

public class RmDigits {

	public static void main(String[] args) {
		
		String str = "Java123";
		
		System.out.println(str.replaceAll("[^a-zA-Z]", ""));
	}

}
