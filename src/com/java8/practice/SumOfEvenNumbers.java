package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SumOfEvenNumbers {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(2,3,4,5,6,7,8,10);
		
		int sum = numbers.stream()
				.filter(n-> n % 2 ==0)
				.mapToInt(Integer::intValue)
				.sum();		
		System.out.println(sum);

	}

}
