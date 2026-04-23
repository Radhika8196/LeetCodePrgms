package com.examples;


public class uniqueEleInArr {

	public static void main(String[] args) {

		int[] a = {1,6, 4, 8, 6, 4, 7, 1}; //-->1,4,6,7,8
		
		uniqueEleArr(a);

	}

	private static void uniqueEleArr(int[] a) {
		int count = 0;
        System.out.print("Unique Aray elements: ");

		for(int i = 0;i<a.length;i++)
		{
			count = 0;
			for(int j = 0;j<a.length;j++)
			{
				if(a[i] == a[j])
					count++;		
		}	
			if(count == 1)
				System.out.print(a[i] + " ");

		}
		
	}
	
}