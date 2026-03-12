package com.java8.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ListSort {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(9,3,5,89,8,2,10,4,13,1);
		
		List<Integer> ascending = numbers.stream()
				.sorted()
				.collect(Collectors.toList());
		
		List<Integer> descending = numbers.stream()
										.sorted(Comparator.reverseOrder())
										.collect(Collectors.toList());
		
		System.out.println("ascending order: "+ascending);
		System.out.println("descending order: "+descending);
										
	}

}
