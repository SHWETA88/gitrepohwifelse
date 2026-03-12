package com.java8.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestofJava8Functions {
	
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(-1,2,5,6,2,4,8,6,9,5,0,10,9,98);
		List<String> name = Arrays.asList("Shweta","Aayansh","Akshay","MUMMA");
		
		List<Character> list1 = Arrays.asList('a','f','e','j','k','m','l');
		List<Character> list2 = Arrays.asList('a','o','p','j','w','m','l');
		
		//print common characters from 2 lists
		//list1.stream().filter(list2::contains).forEach(System.out::println);

		//merge 2 lists
		/*
		 * List<Character> charelement = Stream.concat(list1.stream(),
		 * list2.stream()).distinct().collect(Collectors.toList());
		 * System.out.println(charelement);
		 */
		
		//convert to uppercase
		//name.stream().map(String::toUpperCase).forEach(System.out::println);
		
		//convert to lowercase
		//name.stream().map(String::toLowerCase).forEach(System.out::println);
		
		//firstname with alphabet
		/*
		 * String firstName = name.stream().filter(n ->
		 * n.startsWith("A")).findFirst().get(); System.out.println(firstName);
		 */
		
		//sum of numbers
		/*
		 * int sum = list.stream().mapToInt(Integer::intValue).sum();
		 * System.out.println(sum);
		 */
		
		//second highest number
		/*
		 * int secondhighest =
		 * list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst(
		 * ).get(); System.out.println(secondhighest);
		 */
		
		//Even Number
		/*
		 * List<Integer> listOfNumber = Arrays.asList(2,3,5,7,8,9,10,15,26,89,68);
		 * 
		 * List<Integer> evenNumber = listOfNumber.stream() .filter(n -> n % 2 == 0)
		 * .collect(Collectors.toList());
		 * 
		 * System.out.println(evenNumber);
		 */	
		
		//sort the list ascending order
		//list.stream() .sorted().forEach(System.out::println);
		
		
		//sort decending order
		//list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		//Max Number
		/*
		 * int max = list.stream().max(Integer::compare).get(); System.out.println(max);
		 */
		
		//min number
		//int min = list.stream().min(Integer::compare).get(); System.out.println(min);
			
		
		//count numbers
		/*
		 * long count = list.stream().count(); System.out.println(count);
		 */
		//Remove Duplicate element
		/*
		 * list.stream() .distinct() .forEach(System.out::println);
		 */
		
	
	}
	
	
	
}
