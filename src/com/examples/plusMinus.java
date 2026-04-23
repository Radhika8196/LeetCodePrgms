package com.examples;

	
	import java.io.*;
	import java.util.*;
	import java.util.stream.*;
	import static java.util.stream.Collectors.toList;

	class Result {

	    /*
	     * Complete the 'plusMinus' function below.
	     *
	     * The function accepts INTEGER_ARRAY arr as parameter.
	     */

	    public static void plusMinus(List<Integer> arr) {
	     int n = arr.size();
	  
	     double postCtn = 0, negCtn = 0, zeroCtn = 0;
	     for(int i =0;i<n;i++)
	     {
	        if(arr.get(i)>0)
	             postCtn++;
	        else
	            if(arr.get(i)<0)
	                negCtn++;
	            else
	                zeroCtn++;
	    }
	     String formattedValue1 = String.format("%.6f", (postCtn / n));
	     System.out.println(formattedValue1);
	    
	     String formattedValue2 = String.format("%.6f", (negCtn / n));
	     System.out.println(formattedValue2);
	     
	      String formattedValue3 = String.format("%.6f", (zeroCtn / n));
	      System.out.println(formattedValue3);

	}
	}
	public class plusMinus {
	    public static void main(String[] args) throws IOException {
	        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

	        int n = Integer.parseInt(bufferedReader.readLine().trim());

	        List<Integer> arr = Stream.of(bufferedReader.readLine()
	             .replaceAll("\\s+$", "").split(" "))
	            .map(Integer::parseInt)
	            .collect(toList());

	        Result.plusMinus(arr);

	        bufferedReader.close();
	    }
	}

