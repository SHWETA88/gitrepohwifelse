package com.javapractice;

import java.util.Arrays;
import java.util.List;

public class StreamAPIDemo {
	
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,8);
		
		numbers.stream()
				.filter(n -> n%2 == 0)
				.map(n-> n*n)
				.forEach(System.out::println);
	}

}
