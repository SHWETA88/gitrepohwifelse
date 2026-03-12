package com.collection.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,7,9,1,0,8,9,3,5,6,3,6);
		
		Set<Integer> unique = new HashSet<Integer>(numbers);
		List<Integer> uniqueList = new ArrayList<Integer>(unique);
		
		Collections.sort(uniqueList);
		
		System.out.println("Original numbers: "+numbers);
		System.out.println("Sorted and unique numbers: "+uniqueList);
		System.out.println("Hello, Welcome ");

	}

}
