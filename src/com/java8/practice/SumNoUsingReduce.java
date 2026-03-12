package com.java8.practice;

import java.util.Arrays;
import java.util.List;

public class SumNoUsingReduce {
	
	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(10,90,20,40);
		
		int sum = number.stream()
				.reduce(0,(a,b)-> a + b );
		
		System.out.println(sum);
	}

}
