package com.collection.practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class CountElementFrequency {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Shweta", "Aayansh","Akshay","Aayansh","Akshay");
		
		Map<String, Integer> countNames =  new HashMap<String, Integer>();
		
		for(String name : names) {
			if(countNames.containsKey(name)) {
				countNames.put(name, countNames.get(name)+1);
			}else {
				countNames.put(name, 1);
			}
		}
		System.out.println(countNames);
	}

}
