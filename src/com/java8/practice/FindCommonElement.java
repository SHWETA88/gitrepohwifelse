package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindCommonElement {

	public static void main(String[] args) {
		
		List<String> list1 = Arrays.asList("l","a","i","e","p","n","d");
		List<String> list2= Arrays.asList("s","d","e","a","i","z","g");

		List<String> commonList = list1.stream()
				.filter(list2::contains)
				
				.collect(Collectors.toList());
		
		System.out.println(commonList);
	}

}
