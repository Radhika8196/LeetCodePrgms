package com.examples;


	import java.io.*;
	import java.math.*;
	import java.security.*;
	import java.text.*;
	import java.util.*;
	import java.util.concurrent.*;
	import java.util.function.*;
	import java.util.regex.*;
	import java.util.stream.*;
	import static java.util.stream.Collectors.joining;
	import static java.util.stream.Collectors.toList;




	public class missingNumber {
	    public static void main(String[] args) throws IOException {
	     /*   BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

	        int orderNumbersCount = Integer.parseInt(bufferedReader.readLine().trim());

	        List<Integer> orderNumbers = IntStream.range(0, orderNumbersCount).mapToObj(i -> {
	            try {
	                return bufferedReader.readLine().replaceAll("\\s+$", "");
	            } catch (IOException ex) {
	                throw new RuntimeException(ex);
	            }
	        })
	            .map(String::trim)
	            .map(Integer::parseInt)
	            .collect(toList());
*/
//	    	 List<Integer> orderNumbers = new ArrayList<>();
	    	
//	    	 List<Integer>  orderNumbers = List.of(1,3,5,4,-1);
	        
	        int result = findSmallestMissingPositive();

	        System.out.println("result: " +result);

//	        bufferedReader.close();
	    }
	    
	    public static int findSmallestMissingPositive() {
//	   	 List<Integer>  orderNumbers = List.of(1,3,5,4,-1);
	   	 int orderNumbers[] = {1,3,5,4,-1};
	    	
	        int n = orderNumbers.length, curr = 0, k=-1,j = 0;
	        
	        
	        for(int i = 1; i< n; i++)
	        {
	            curr = orderNumbers[i];

	            j = i-1;
	            
	            while(j>=0 && orderNumbers[j]>curr)
	            {

	               orderNumbers[j+1] = orderNumbers[j];
	               j--;

	            }
	          
		        orderNumbers[j+1] = curr;
	            
	        }
	        

  for(int c = 0 ; c< n;c++)
     System.out.println(orderNumbers[c]);
	        
	        
//	        int sum = (orderNumbers[n-1] * (orderNumbers[n-1] +1) )/2;  //actual sum
//	        int arrSum = 0;
//	        	
//		        for(int y = 0 ; y< n;y++)
//		        	if(orderNumbers[y]>=0)
//		        		arrSum = arrSum+ orderNumbers[y];
//	        
//	        
//	        return sum-arrSum;
	        for(int x = 1 ; x<=n;x++)
	        	
	        {
	        
	        for(int y = 0 ; y< n;y++)
	        {
	        	if(orderNumbers[y]==x)
	        	{
	        		break;
	        	}
	        		
	        	else
	        		k = x;
	        }
	        }
	        
	        return k;
	    }

	}


