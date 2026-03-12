package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareOfEachNumber {

	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(1,2,3,4,5,6,7,8,9,6,8);
		
		List<Integer> square = number.stream()
				.distinct()
			.map(n-> n * n)
			 // if you want distinct number of square 
			.collect(Collectors.toList());
		
		System.out.println(square);
	}

}
