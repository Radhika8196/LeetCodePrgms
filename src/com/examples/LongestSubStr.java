package com.examples;

import java.util.HashSet;

public class LongestSubStr {

	public static void main(String[] args) {
	
		        String str = "abcabcbb";

		        HashSet<Character> set = new HashSet<>();
		        int j = 0, maxLength = 0;
		        double d;
		        char c;
		        
		        String longest = "";
		        for (int i = 0; i < str.length(); i++) {

		            while (set.contains(str.charAt(i))) {
		                set.remove(str.charAt(j));
		                j++;
		            }

		            set.add(str.charAt(i));

		            if (i - j + 1 > maxLength) {
		                maxLength = i - j + 1;
		                longest = str.substring(j, i + 1);
		            }
		        }

		        System.out.println("Longest substring: " + longest);
		        System.out.println("Length: " + maxLength);
	}
}


/* import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");

        // Get all links
        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Total links: " + links.size());

        for (WebElement link : links) {

            String url = link.getAttribute("href");

            // Skip if null or empty
            if (url == null || url.isEmpty()) {
                continue;
            }

            try {
                URL linkUrl = new URL(url);
                HttpURLConnection conn = (HttpURLConnection) linkUrl.openConnection();

                conn.setRequestMethod("HEAD");
                conn.connect();

                int responseCode = conn.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println(url + " ---> Broken link ("
                            + responseCode + ")");
                } else {
                    System.out.println(url + " ---> Valid link ("
                            + responseCode + ")");
                }

            } catch (Exception e) {
                System.out.println(url + " ---> Exception occurred");
            }
        }

        driver.quit();
    }
} */

