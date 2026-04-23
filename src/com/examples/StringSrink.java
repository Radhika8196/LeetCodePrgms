package com.examples;

// "aaabbcccc" → "a3b2c4”

// hashMap

// Stringbuffer()

import java.util.*;
class StringSrink {
    public static void main(String[] args) {
    
    String S = "aaabbcccc";
    
    String result = stringSrink(S);
    System.out.println(result);
    
    }
    static String stringSrink(String S)
    {
        if(S.length()<=0)
          return "-1";
        else
        {
        char[] ch = S.toCharArray(); //[a,a,a]
        
        HashMap<Character, Integer> hm = new HashMap<>();
        
        for(char c : ch)
        {
            hm.put(c, hm.getOrDefault(c,0)+1); //count char
        }
        
       // Map<Character, Integer> mapData = hm.entrySet();
        
        StringBuffer sb = new StringBuffer();

        for(char key: hm.keySet()){
            sb.append(key);
             sb.append(hm.get(key));  //a3b2c4
        }
       return sb.toString();
        }
    }
    
}