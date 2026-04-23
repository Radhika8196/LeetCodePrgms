package com.examples;

public class vowelsConsonants {

	public static void main(String[] args) {

		String str = "Automation123";
		System.out.println(str.length());

		String alpha = str.replaceAll("\\d","");
		System.out.println(alpha);
		System.out.println(alpha.length());
		
		String vowels = str.replaceAll("[^aeiouAEIOU]", "");
		
		System.out.println(vowels);
		System.out.println(vowels.length());

		System.out.println(alpha.length()-vowels.length());
		
		String consont = alpha.replaceAll("[^a-zA-Z&&[^aeiouAEIOU]]", "");
		System.out.println(consont);
		System.out.println(consont.length());

	}

}
