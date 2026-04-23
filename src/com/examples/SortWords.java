package com.examples;

public class SortWords {

	public static void main(String[] args) {

	  String s = "Mango Apple Banana";
		
	  String[] arr = s.split(" ");
	  
	  String temp = "";
	  
	  for(int i = 0;i<arr.length;i++)
	  {
		 for(int j = i+1;j<arr.length;j++)
		 {
			 if(arr[i].charAt(0)> arr[j].charAt(0))
			 {
				 temp = arr[j];
				 arr[j] = arr[i];
				 arr[i] = temp;
			 }
				
		 }
		 
	  }
	  
		  System.out.print(String.join(" ",arr));
		
	}

}



