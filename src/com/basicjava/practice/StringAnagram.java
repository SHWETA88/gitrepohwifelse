package com.basicjava.practice;

import java.util.Arrays;
import java.util.Scanner;

public class StringAnagram {

	/*
	 * public static void main(String[] args) { String str1 = "listen"; String str2
	 * = "silent";
	 * 
	 * char[] arr1 = str1.toCharArray(); char[] arr2 = str2.toCharArray();
	 * 
	 * Arrays.sort(arr1); Arrays.sort(arr2);
	 * 
	 * boolean isAnagram = Arrays.equals(arr1, arr2);
	 * System.out.println("Strings are anagram: "+isAnagram);
	 * 
	 * 
	 * }
	 */
	



	    static boolean isAnagram(String a, String b) {
	        a = a.replaceAll("\\s","").toLowerCase();
	        b = b.replaceAll("\\s","").toLowerCase();

	         if (a.length() != b.length()) return false;

	        for (int i = 0; i < a.length(); i++) {
	            char c = a.charAt(i);
	            int index = b.indexOf(c);
	            if (index == -1) {
	                return false;
	            }
	            // remove found character from s2
	            b = b.substring(0, index) + b.substring(index + 1);
	        }
	        return  b.isEmpty();
	       
	    }
	    
	    static boolean isStringAnagram(String a, String b) {
	    	
	    	a=a.toLowerCase();
	    	b=b.toLowerCase();
	    	
	    	if(a.length() != b.length()) {
	    		return false;
	    	}
	    	
	    	
	    	int count[]= new int[26];
	    	
	    	for(int i = 0; i < a.length(); i++) {
	    		count[a.charAt(i)- 'a']++;
	    		count[b.charAt(i)- 'a']--;
	    	}
	    	
	    	for (int i : count) {
				if(i != 0) {
					return false;
				}
			}
	    	
			return true;
	    }

	  public static void main(String[] args) {
	    
	        Scanner scan = new Scanner(System.in);
	        String a = scan.next();
	        String b = scan.next();
	        scan.close();
	        boolean ret = isStringAnagram(a, b);
	        System.out.println( (ret) ? "Anagrams" : "Not Anagrams" );
	    }
}


