package com.java8.practice;

import java.util.Arrays;
import java.util.List;

public class FindMaxElement {

	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(10,90,89,345, 87,233);
		
		int maxNum = number.stream()
				.max(Integer::compareTo)
				.get();
		
		System.out.println(maxNum);
 
	}

}
