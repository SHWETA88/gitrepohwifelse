package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUppercase {
	
	public static void main(String[] args) {
		List<String> language = Arrays.asList("java","akshay","aayansh","shweta");
		
		List<String> langUpper = language.stream()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		
		System.out.println(langUpper);
	}

}
