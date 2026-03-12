package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindWithStartGivenLetter {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Shweta","Akshay","Aayansh","Amey");
		
		List<String> result = names.stream()
					.filter(n-> n.startsWith("S"))
					.collect(Collectors.toList());
					//.forEach(System.out::println);
				
		System.out.println(result);
	}
	
	
}
