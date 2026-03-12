package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FirstNameStartWithLetter {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Suhas","Aayansh","Aarav","Shweta","Puja","Akshay");
		
		names.stream()
		     .filter(n-> n.startsWith("A"))
		     .findFirst()
		     .ifPresent(System.out::println);
	}
}
