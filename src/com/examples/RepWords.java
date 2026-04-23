package com.examples;

public class RepWords {

	public static void main(String[] args) {

		String s = "I like Tea";	
		String old = "Tea";
		String rep ="Java";
		
		String[] arr = s.split(" ");
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].equalsIgnoreCase(old))
			{
				arr[i] = "Java";
			}
		}
	
		System.out.print(String.join(" ", arr));

	}

}
