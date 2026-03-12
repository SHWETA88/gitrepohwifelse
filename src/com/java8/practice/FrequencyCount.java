package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyCount {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("shweta","Aayansh","shweta","Akshay","shweta","Akshay");

		Map<String, Long> namesdetails = names.stream()
			.collect(Collectors.groupingBy(s-> s,Collectors.counting()));
		
		System.out.println(namesdetails);
		
	}

}
