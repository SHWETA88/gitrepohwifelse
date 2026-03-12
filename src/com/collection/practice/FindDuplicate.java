package com.collection.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicate {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Akshay","Shweta","Aayansh","Omkar","Akshay","Aayansh");
		
		Set<String> unique = new HashSet<String>();
		Set<String> duplicate = new HashSet<String>();
		
		for(String name : names) {
			if(!unique.add(name)) {
			duplicate.add(name);
			}
		}
		System.out.println(duplicate);
	}
}
