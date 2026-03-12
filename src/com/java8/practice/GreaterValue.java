package com.java8.practice;

import java.util.Arrays;
import java.util.List;

public class GreaterValue {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(23,89,10,56,100,456,933);

		long noCount = numbers.stream()
				.filter(n-> n > 80)
				.count();
		
		System.out.println(noCount);
	}

}
