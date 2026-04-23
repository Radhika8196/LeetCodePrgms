package com.examples;

import java.util.Arrays;

public class SortChar {

	public static void main(String[] args) {
		String s = "rock";
		char[] ch = s.toCharArray();
		
		StringBuilder sb = new StringBuilder();
		Arrays.sort(ch);
		String s1 = new String(ch);

		for(int i = 0;i<s1.length();i++)
		{
			sb.append(s1.charAt(i));

		}
		
		System.out.println(sb.toString());

		
		// 2nd method

        String str = "programming";
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] > chars[j])
                {
                    char temp = chars[i];
                    chars[i] = chars[j];
                    chars[j] = temp;
                }
            }
        }

        System.out.println(new String(chars));
    }
	    }
	


