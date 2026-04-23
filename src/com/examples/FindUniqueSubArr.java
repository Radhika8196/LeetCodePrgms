package com.examples;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class FindUniqueSubArr {

	public static void main(String[] args) {

		int[] a = {1,6, 4, 8, 6, 4, 7, 1}; //-->1,4,6,7,8

		//		arrWithUniqueEle_hashSet(a);
		arrWithUniqueEle_twoPointers(a);
		//		arrWithUniqueEle_hashMap(a);

	}




	private static void arrWithUniqueEle_hashSet(int[] a) {
		HashSet<Integer> hs = new HashSet<>();

		for(int i : a)
		{
			hs.add(i);

		}

		System.out.println("Array with unique elements by hashSet: " + hs);
	}		


	private static void arrWithUniqueEle_hashMap(int[] a) {
		HashMap<Integer, Integer> hm = new HashMap<>();

		for(int i=0; i< a.length; i++)
		{
			hm.putIfAbsent(a[i], hm.getOrDefault(a[i], 0)+1);

		}

		System.out.println("Array with unique elements by hashmap: " + hm.keySet());
	}	

	private static void arrWithUniqueEle_twoPointers(int[] arr) {

		 int n = arr.length;
	        int[] temp = new int[n];
	        int index = 0;

	        for (int i = 0; i < n; i++) {
	            int found = 0;
	            for (int j = 0; j < index; j++) {
	                if (arr[i] == temp[j]) {
	                    found = 1;
	                    break;
	                }
	            }
	            if (found>0) {
	                temp[index++] = arr[i];
	            }
	        }

	        // Copy to array of correct size
	        int[] distinctArray = new int[index];
	        for (int i = 0; i < index; i++) {
	            distinctArray[i] = temp[i];
	            
	            
//	            for( int x : Arrays.toString(distinctArray))
	    		System.out.println(Arrays.toString(distinctArray));
	            
			}
	        
		}
	}
